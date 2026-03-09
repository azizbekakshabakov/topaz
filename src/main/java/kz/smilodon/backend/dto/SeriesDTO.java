package kz.smilodon.backend.dto;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class SeriesDTO {
    String field;
    Collection<String> fieldValues;
    String seriesField;
    List<NodeDTO> nodes;
}
