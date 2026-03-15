package kz.smilodon.backend.serv.series;

import kz.smilodon.backend.dto.NodeDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.entity.RangeDocumentStat;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Service
public class DateSeriesConverter {

    static int ELEMENTS_IN_ONE_BAR = 7;

    private static List<String> sortFieldByTotalCount(
            List<RangeDocumentStat> stats,
            Function<RangeDocumentStat, String> statFieldGetter
    ) {
        Map<String, Long> map = new HashMap<>();

        for (var stat : stats) map.merge( statFieldGetter.apply(stat), stat.getCount(), Long::sum );

        return map.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .toList();
    }

    // TODO GET RID OF UNNECESSARY SORTING
    private static List<String> sortDateFieldByTotalCount(
            List<RangeDocumentStat> stats
    ) {
        Set<LocalDate> dates = new LinkedHashSet<>();
        for (var stat : stats) dates.add( stat.getDate() );

        return dates.stream()
                .sorted()
                .map(LocalDate::toString)
                .collect(Collectors.toList());
    }

    public SeriesDTO convert(
            List<RangeDocumentStat> stats,
            String fieldName,
            String seriesFieldName,
            Integer entryAmount,
            Boolean includeOthers
    ) {
        var sortedFieldOneDistinctValues = sortDateFieldByTotalCount( stats );
        if (entryAmount != null) sortedFieldOneDistinctValues = sortedFieldOneDistinctValues.stream()
                .limit( entryAmount )
                .toList();
        var fieldTwoDistinctValues = sortFieldByTotalCount(stats, RangeDocumentStat::getField);

        var statsMap = createStatsMap(stats, sortedFieldOneDistinctValues);

        List<NodeDTO> nodes = new ArrayList<>();
        fillNodes(fieldTwoDistinctValues, sortedFieldOneDistinctValues, statsMap, nodes);

        if (includeOthers) addOthersNode(sortedFieldOneDistinctValues, fieldTwoDistinctValues, statsMap, nodes);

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

    private static @NonNull LinkedHashMap< String, Map<String, Long> > createStatsMap(
            List<RangeDocumentStat> stats,
            List<String> sortedFieldOneDistinctValues
    ) {
        var statsMap = new LinkedHashMap< String, Map<String, Long> >();
        for (String firstField : sortedFieldOneDistinctValues) statsMap.put( firstField, new HashMap<>() );

        for (var stat : stats) {
            var secondFieldMap = statsMap.get( stat.getDate().toString() );
            if (secondFieldMap != null)
                secondFieldMap.put(stat.getField(), stat.getCount());
        }
        return statsMap;
    }

}
