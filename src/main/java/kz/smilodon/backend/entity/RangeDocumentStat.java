package kz.smilodon.backend.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.ZonedDateTime;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class RangeDocumentStat implements Comparable<RangeDocumentStat> {

    LocalDate date;
    String field;
    Long count;

    public RangeDocumentStat(ZonedDateTime date, String field, Long count) {
        this.date = date.toLocalDate();
        this.field = field;
        this.count = count;
    }

    @Override
    public int compareTo(RangeDocumentStat that) {
        return this.date.compareTo( that.date );
    }
}
