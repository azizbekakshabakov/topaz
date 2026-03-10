package kz.smilodon.backend.dto;

import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class FlatChartSeriesDTO {

    private String field;
    private List<String> values;
    private List<Long> counts;

    public FlatChartSeriesDTO(String field, List<SingleFieldDocumentStat> stats) {
        this.field = field;

        this.values = new ArrayList<>();
        this.counts = new ArrayList<>();
        for (var stat : stats) {
            values.add( stat.getValue() );
            counts.add( stat.getCount() );
        }
    }

}
