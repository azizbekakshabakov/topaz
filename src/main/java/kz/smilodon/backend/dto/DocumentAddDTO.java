package kz.smilodon.backend.dto;

import jakarta.validation.constraints.Pattern;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DocumentAddDTO {

    String title;
    String text;
//    Long publishedTimestamp;
    @Pattern(regexp = "^(https?://)?(([\\w-]+\\.)+[\\w-]+)(:\\d+)?(/[^\\s]*)?$")
    String url;
    @Pattern(regexp = "^[a-zA-Z0-9-]+\\.[a-zA-Z]{2,}$")
    String site;
    String country;
    String language;
    List<String> categories;

}
