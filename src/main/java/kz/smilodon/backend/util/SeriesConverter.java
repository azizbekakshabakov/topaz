package kz.smilodon.backend.util;

import kz.smilodon.backend.repo.DocumentStat;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.*;
import java.util.stream.Collectors;

public class SeriesConverter {

    public static Set<Map.Entry<String, Long>> sortByTotalCount(List<DocumentStat> stats) {
        Set<String> firstFieldValues = new HashSet<>();
        for (var stat : stats) firstFieldValues.add( stat.getFieldOne() );

        Map<String, Long> map = new HashMap<>();

//        for (String firstFieldValue : firstFieldValues) {
//            map.put(firstFieldValue, 0L);
//        }

        for (var stat : stats) {
            map.merge( stat.getFieldOne(), stat.getCount(), Long::sum );
        }

        return map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
//                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }

    public static Series convert(List<DocumentStat> stats, String fieldName, String seriesFieldName) {
        var seriesValues = new HashSet<String>();
        for (var stat : stats) seriesValues.add( stat.getFieldTwo() );

        var firstFields = new HashMap<String, Map<String, Long>>();
        for (var stat : stats) {
            var firstField_to_secondField_map = firstFields.get(stat.getFieldOne());
            if (firstField_to_secondField_map == null) {
                firstFields.put(stat.getFieldOne(), new HashMap<>());
                firstField_to_secondField_map = firstFields.get(stat.getFieldOne());
            }

            firstField_to_secondField_map.put(stat.getFieldTwo(), stat.getCount());
        }

        List<Node> nodes = new ArrayList<>();
//        sortByTotalCount( stats );
        for (Map.Entry< String, Map<String, Long> > firstField : firstFields.entrySet()) {
            List<Long> seriesCounts = new ArrayList<>();
            for (var seriesValue : seriesValues) {
                Long count = firstField.getValue().getOrDefault(seriesValue, 0L);
                seriesCounts.add( count );
            }
            nodes.add( new Node(firstField.getKey(), seriesCounts) );
        }

        // sort


        return new Series(fieldName, seriesFieldName, seriesValues, nodes);
    }

    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    @RequiredArgsConstructor
    public static class Series {
        String field;
        String seriesField;
        Set<String> seriesValues;
        List<Node> nodes;
    }

    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    @RequiredArgsConstructor
    public static class Node {
        String value;
        List<Long> seriesCounts;
    }

}
