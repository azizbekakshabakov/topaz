package kz.smilodon.backend.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.ZonedDateTime;
import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DocumentReturnDTO {

    String title;
    String text;
    ZonedDateTime publishedTimestamp;
    String url;
    String site;
    String country;
    String language;
    List<String> categories;

}
