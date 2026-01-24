package kz.smilodon.backend.entity;

import jakarta.persistence.*;
import kz.smilodon.backend.enumeration.Category;
import kz.smilodon.backend.enumeration.Country;
import kz.smilodon.backend.enumeration.Language;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "document_t")
public class Document {

    @Id @GeneratedValue
    String id;
    String title;
    String text;
    Long publishedTimestamp;
    String url;
    String site; // get with regex
    String country;
    String language;
    List<String> categoryIds;

}
