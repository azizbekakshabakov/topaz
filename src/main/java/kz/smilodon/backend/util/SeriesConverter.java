package kz.smilodon.backend.util;

import kz.smilodon.backend.dto.NodeDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.entity.DocumentStat;

import java.util.*;
import java.util.stream.Collectors;

public class SeriesConverter {

    private static final int ELEMENTS_IN_ONE_BAR = 7;

    private static LinkedHashSet<String> sortFirstFieldByTotalCount(List<DocumentStat> stats) {
        Map<String, Long> map = new HashMap<>();

        for (var stat : stats) map.merge( stat.getFieldOne(), stat.getCount(), Long::sum );

        return map.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private static LinkedHashSet<String> sortSecondFieldByTotalCount(List<DocumentStat> stats) {
        Map<String, Long> map = new HashMap<>();

        for (var stat : stats) map.merge( stat.getFieldTwo(), stat.getCount(), Long::sum );

        return map.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public static SeriesDTO convert(List<DocumentStat> stats, String fieldName, String seriesFieldName, int entryAmount) {
        var sortedFieldOneDistinctValues = sortFirstFieldByTotalCount( stats ).stream()
                .limit( entryAmount )
                .collect(Collectors.toCollection( LinkedHashSet::new ));
        var fieldTwoDistinctValues = sortSecondFieldByTotalCount(stats);

        var fullMap = new LinkedHashMap<String, Map<String, Long>>();
        for (String firstField : sortedFieldOneDistinctValues) fullMap.put( firstField, new HashMap<>() );

        for (var stat : stats) {
            var firstField_to_secondField_map = fullMap.get( stat.getFieldOne() );
            if (firstField_to_secondField_map != null)
                firstField_to_secondField_map.put(stat.getFieldTwo(), stat.getCount());
        }


        List<NodeDTO> nodes = new ArrayList<>();
        for (String fieldTwoValue : fieldTwoDistinctValues.stream().limit(ELEMENTS_IN_ONE_BAR).collect(Collectors.toCollection(LinkedHashSet::new))) {
            List<Long> seriesCounts = new ArrayList<>();
            for (String fieldOneValue : sortedFieldOneDistinctValues) {
                Long count = fullMap.get( fieldOneValue ).getOrDefault( fieldTwoValue, 0L );
                seriesCounts.add( count );
            }
            if ( seriesCounts.stream().anyMatch(aSeriesValue -> aSeriesValue > 0) ) // skip a node with all 0 values in its series
                nodes.add( new NodeDTO(fieldTwoValue, seriesCounts) );
        }

        List<Long> seriesCounts = new ArrayList<>();
        for (String fieldOneValue : sortedFieldOneDistinctValues) {
            long otherSecondFieldValuesSum = 0L;
            for (String fieldTwoValue : fieldTwoDistinctValues.stream().skip(ELEMENTS_IN_ONE_BAR).collect(Collectors.toCollection(LinkedHashSet::new))) {
                long count = fullMap.get( fieldOneValue ).getOrDefault( fieldTwoValue, 0L );
                otherSecondFieldValuesSum += count;
            }
            seriesCounts.add( otherSecondFieldValuesSum );
        }
        if ( seriesCounts.stream().anyMatch(aSeriesValue -> aSeriesValue > 0) ) // skip a node with all 0 values in its series
            nodes.add( new NodeDTO("Остальные", seriesCounts) );

        return new SeriesDTO(fieldName, sortedFieldOneDistinctValues, seriesFieldName, nodes);
    }

}
