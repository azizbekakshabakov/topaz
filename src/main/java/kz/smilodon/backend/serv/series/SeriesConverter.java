package kz.smilodon.backend.serv.series;

import kz.smilodon.backend.dto.NodeDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.entity.TwoFieldDocumentStat;
import kz.smilodon.backend.entity.RangeDocumentStat;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;

//TODO try generic+AbstractConverter or generic+StatInterface
@Service
public class SeriesConverter {

    private static final int ELEMENTS_IN_ONE_BAR = 6;

    private static List<String> sortFieldByTotalCount(
            List<TwoFieldDocumentStat> stats,
            Function<TwoFieldDocumentStat, String> statFieldGetter
    ) {
        Map<String, Long> map = new HashMap<>();

        for (var stat : stats) map.merge( statFieldGetter.apply(stat), stat.getCount(), Long::sum );

        return map.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .toList();
    }

    private static List<LocalDate> sortDateFieldByTotalCount(
            List<RangeDocumentStat> stats
    ) {
        Set<LocalDate> dates = new LinkedHashSet<>();
        for (var stat : stats) dates.add( stat.getDate() );

        return dates.stream()
//                .sorted(dates.spliterator().getComparator())
                .toList();
    }

//    public static SeriesDTO convertToTwoFieldSeries(List<DocumentStat> stats, String fieldName, String seriesFieldName, int entryAmount) {
//        return convert(
//                stats,
//                fieldName,
//                seriesFieldName,
//                entryAmount,
//                objects -> sortFieldByTotalCount(objects, DocumentStat::getFieldOne)
//        );
//    }
//    public static SeriesDTO convertToRangeSeries(List<DocumentStat> stats, String fieldName, String seriesFieldName, int entryAmount) {
//        return convert(
//                stats,
//                fieldName,
//                seriesFieldName,
//                entryAmount,
//                SeriesConverter::sortDateFieldByTotalCount
//        );
//    }

    public SeriesDTO convert(
            List<TwoFieldDocumentStat> stats,
            String fieldName,
            String seriesFieldName,
            Integer entryAmount//,
//            Function<List<RangeDocumentStat>, List<String>> fieldOneSorter
    ) {
        var sortedFieldOneDistinctValues = sortFieldByTotalCount( stats, TwoFieldDocumentStat::getFieldOne);
        if (entryAmount != null) sortedFieldOneDistinctValues = sortedFieldOneDistinctValues.stream()
                .limit( entryAmount )
                .toList();
        var fieldTwoDistinctValues = sortFieldByTotalCount(stats, TwoFieldDocumentStat::getFieldTwo);

        var statsMap = createStatsMap(stats, sortedFieldOneDistinctValues);

        List<NodeDTO> nodes = new ArrayList<>();
        fillNodes(fieldTwoDistinctValues, sortedFieldOneDistinctValues, statsMap, nodes);

        addOthersNode(sortedFieldOneDistinctValues, fieldTwoDistinctValues, statsMap, nodes);

        return new SeriesDTO(fieldName, sortedFieldOneDistinctValues, seriesFieldName, nodes);
    }

    private static void addOthersNode(List<String> sortedFieldOneDistinctValues, List<String> fieldTwoDistinctValues, LinkedHashMap<String, Map<String, Long>> statsMap, List<NodeDTO> nodes) {
        List<Long> seriesCounts = new ArrayList<>();
        for (String fieldOneValue : sortedFieldOneDistinctValues) {
            long otherSecondFieldValuesSum = 0L;
            for (String fieldTwoValue : fieldTwoDistinctValues.stream().skip(ELEMENTS_IN_ONE_BAR).toList()) {
                long count = statsMap.get( fieldOneValue ).getOrDefault( fieldTwoValue, 0L );
                otherSecondFieldValuesSum += count;
            }
            seriesCounts.add( otherSecondFieldValuesSum );
        }
        if ( seriesCounts.stream().anyMatch(aSeriesValue -> aSeriesValue > 0) ) // skip a node with all 0 values in its series
            nodes.add( new NodeDTO("Остальные", seriesCounts) );
    }

    private static void fillNodes(List<String> fieldTwoDistinctValues, List<String> sortedFieldOneDistinctValues, LinkedHashMap<String, Map<String, Long>> statsMap, List<NodeDTO> nodes) {
        for (String fieldTwoValue : fieldTwoDistinctValues.stream().limit(ELEMENTS_IN_ONE_BAR).toList()) {
            List<Long> seriesCounts = new ArrayList<>();
            for (String fieldOneValue : sortedFieldOneDistinctValues) {
                Long count = statsMap.get( fieldOneValue ).getOrDefault( fieldTwoValue, 0L );
                seriesCounts.add( count );
            }
            if ( seriesCounts.stream().anyMatch(aSeriesValue -> aSeriesValue > 0) ) // skip a node with all 0 values in its series
                nodes.add( new NodeDTO(fieldTwoValue, seriesCounts) );
        }
    }

    private static @NonNull LinkedHashMap< String, Map<String, Long> > createStatsMap(List<TwoFieldDocumentStat> stats, List<String> sortedFieldOneDistinctValues) {
        var statsMap = new LinkedHashMap< String, Map<String, Long> >();
        for (String firstField : sortedFieldOneDistinctValues) statsMap.put( firstField, new HashMap<>() );

        for (var stat : stats) {
            var secondFieldMap = statsMap.get( stat.getFieldOne() );
            if (secondFieldMap != null)
                secondFieldMap.put(stat.getFieldTwo(), stat.getCount());
        }
        return statsMap;
    }

}
