package kz.smilodon.backend.util;

import kz.smilodon.backend.repo.DocumentStat;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.*;

public class SeriesConverter {

    public static Series convert(List<DocumentStat> stats, String fieldName, String seriesFieldName) {
        var seriesValues = new HashSet<String>();
        for (var stat : stats) seriesValues.add( stat.getFieldTwo() );

        var firstFields = new HashMap<String, Map<String, Long>>();
        for (var stat : stats) {
            var firstField_to_secondField_map = firstFields.get(stat.getFieldOne());
            if (firstField_to_secondField_map == null)
                firstField_to_secondField_map = firstFields.put(stat.getFieldOne(), new HashMap<>());

            firstField_to_secondField_map.put(stat.getFieldTwo(), stat.getCount());
        }

        List<Node> nodes = new ArrayList<>();
        for (var firstField : firstFields.entrySet()) {
            List<Long> seriesCounts = new ArrayList<>();
            for (var seriesValue : seriesValues) {
                Long count = firstField.getValue().getOrDefault(seriesValue, 0L);
                seriesCounts.add( count );
            }
            nodes.add( new Node(firstField.getKey(), seriesCounts) );
        }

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
