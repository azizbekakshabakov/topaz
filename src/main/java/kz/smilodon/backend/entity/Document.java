package kz.smilodon.backend.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@org.springframework.data.elasticsearch.annotations.Document(indexName = "asdfasdfasdf")
public class Document {

    @Id
    String id;



}
