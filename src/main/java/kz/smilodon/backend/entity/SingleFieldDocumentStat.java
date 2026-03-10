package kz.smilodon.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.NonNull;

@Data
@AllArgsConstructor
public class SingleFieldDocumentStat implements Comparable<SingleFieldDocumentStat> {

    private String value;
    private Long count;

    @Override
    public int compareTo(@NonNull SingleFieldDocumentStat other) {
        return Long.compare(this.count, other.count);
    }
}
