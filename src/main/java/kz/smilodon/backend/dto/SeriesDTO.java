package kz.smilodon.backend.dto;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class SeriesDTO {
    String field;
    String seriesField;
    Set<String> seriesValues;
    List<NodeDTO> nodes;
}
