package kz.smilodon.backend.dto;

import kz.smilodon.backend.enumeration.Category;
import kz.smilodon.backend.enumeration.Country;
import kz.smilodon.backend.enumeration.Language;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DocumentSavedDTO {

    String title;
    String text;
    Long publishedTimestamp;
    String url;
    String site;
    Country countryId;
    Language languageId;
    List<Category> categoryIds;

}
