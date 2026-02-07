package kz.smilodon.backend.util;

import kz.smilodon.backend.dto.NodeDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.repo.DocumentStat;

import java.util.*;
import java.util.stream.Collectors;

public class SeriesConverter {

    public static LinkedHashSet<String> sortByTotalCount(List<DocumentStat> stats) {
        Map<String, Long> map = new HashMap<>();

        for (var stat : stats) map.merge( stat.getFieldOne(), stat.getCount(), Long::sum );

        return map.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public static SeriesDTO convert(List<DocumentStat> stats, String fieldName, String seriesFieldName) {
        var seriesValues = new HashSet<String>();
        for (var stat : stats) seriesValues.add( stat.getFieldTwo() );

        var firstFields = new LinkedHashMap<String, Map<String, Long>>();
        for (String firstField : sortByTotalCount( stats )) firstFields.put( firstField, new HashMap<>() );

        for (var stat : stats) {
            var firstField_to_secondField_map = firstFields.get(stat.getFieldOne());
            firstField_to_secondField_map.put(stat.getFieldTwo(), stat.getCount());
        }

        List<NodeDTO> nodes = new ArrayList<>();
        for (Map.Entry< String, Map<String, Long> > firstField : firstFields.entrySet()) {
            List<Long> seriesCounts = new ArrayList<>();
            for (var seriesValue : seriesValues) {
                Long count = firstField.getValue().getOrDefault(seriesValue, 0L);
                seriesCounts.add( count );
            }
            nodes.add( new NodeDTO(firstField.getKey(), seriesCounts) );
        }

        return new SeriesDTO(fieldName, seriesFieldName, seriesValues, nodes);
    }

}
