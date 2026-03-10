package kz.smilodon.backend.dto;

import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FlatChartNodesDTO {

    private String field;
    private List<SingleFieldDocumentStat> nodes;

}
