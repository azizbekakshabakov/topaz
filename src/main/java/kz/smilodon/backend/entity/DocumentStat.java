package kz.smilodon.backend.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.ZonedDateTime;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class DocumentStat {

    String fieldOne;
    String fieldTwo;
    Long count;

    public DocumentStat(ZonedDateTime fieldOne, String fieldTwo, Long count) {
        this.fieldOne = fieldOne.toString();
        this.fieldTwo = fieldTwo;
        this.count = count;
    }

}
