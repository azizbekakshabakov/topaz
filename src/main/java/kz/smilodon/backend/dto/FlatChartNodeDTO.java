package kz.smilodon.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.NonNull;

@Data
@AllArgsConstructor
public class FlatChartNodeDTO implements Comparable<FlatChartNodeDTO> {

    private String field;
    private Long count;

    @Override
    public int compareTo(@NonNull FlatChartNodeDTO other) {
        return Long.compare(this.count, other.count);
    }
}
