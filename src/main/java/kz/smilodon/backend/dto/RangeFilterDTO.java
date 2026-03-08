package kz.smilodon.backend.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.FieldDefaults;

import java.time.ZonedDateTime;

@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode(callSuper = true)
@Data
public class RangeFilterDTO extends FilterDTO {

    ZonedDateTime from;
    ZonedDateTime to;

}
