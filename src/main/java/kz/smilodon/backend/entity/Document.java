package kz.smilodon.backend.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.ZonedDateTime;
import java.util.List;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "document_t")
public class Document {

    @Id @GeneratedValue
    String id;
    @Column(columnDefinition = "TEXT")
    String title;
    @Column(columnDefinition = "TEXT")
    String text;
    ZonedDateTime publishedTimestamp;
    @Column(columnDefinition = "TEXT"/*, unique = true*/)
    String url;
    String site; // get with regex
    String country;
    String language;
    List<String> categories;

}
