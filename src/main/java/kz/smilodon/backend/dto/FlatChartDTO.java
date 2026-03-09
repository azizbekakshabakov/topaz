package kz.smilodon.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FlatChartDTO {

    private String field;
    private List<FlatChartNodeDTO> nodes;

}
