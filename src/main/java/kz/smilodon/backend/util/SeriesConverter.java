package kz.smilodon.backend.util;

import kz.smilodon.backend.repo.DocumentStat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class SeriesConverter {

    public static void convert(List<DocumentStat> stats) {
        var seriesValues = new HashSet<String>();
        for (var stat : stats) seriesValues.add( stat.getFieldTwo() );

        var firstFields = new HashMap<String, Map<String, Long>>();
        for (var stat : stats) {
            var firstField_to_secondField_map = firstFields.get(stat.getFieldOne());
            if (firstField_to_secondField_map == null)
                firstField_to_secondField_map = firstFields.put(stat.getFieldOne(), new HashMap<>());

            firstField_to_secondField_map.put(stat.getFieldTwo(), stat.getCount());

//            var temp = new HashMap<>();
//            temp.put(stat.getFieldOne(), )
//            stat.g
        }

        for (var firstField : firstFields.entrySet()) {
            for (var seriesValue : seriesValues) {
                Long count = firstField.getValue().getOrDefault(seriesValue, 0L);

            }
        }
    }

//    private static record

}
