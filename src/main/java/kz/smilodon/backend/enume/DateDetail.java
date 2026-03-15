package kz.smilodon.backend.enume;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.function.Function;

@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Getter
@RequiredArgsConstructor
public enum DateDetail {

    MONTH("month", ChronoUnit.MONTHS),
    WEEK("week", ChronoUnit.WEEKS),
    DAY("day", ChronoUnit.DAYS);

    String jpaName;
    ChronoUnit chronoUnit;

}
