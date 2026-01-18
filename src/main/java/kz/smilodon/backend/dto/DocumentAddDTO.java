package kz.smilodon.backend.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DocumentAddDTO {

    String title;
    String text;
    Long publishedTimestamp;
    String url;
    String site;
    Byte countryId;
    Byte languageId;
    List<Byte> categoryIds;

}
