package kz.smilodon.backend.enume;

import kz.smilodon.backend.entity.Document;
import lombok.Getter;

import java.util.function.Function;

public enum DocumentField {

    TITLE(Document::getTitle, "title"),
    TEXT(Document::getText, "text"),
    SITE(Document::getSite, "site"),
    COUNTRY(Document::getCountry, "country"),
    LANGUAGE(Document::getLanguage, "language");

    private final Function<Document, String> valueResolver;
    @Getter
    private final String tableColumnName;

    DocumentField(
            Function<Document, String> valueResolver,
            String tableColumnName
    ) {
        this.valueResolver = valueResolver;
        this.tableColumnName = tableColumnName;
    }

    public String extractValue(Document doc) {
        return valueResolver.apply( doc );
    }

}
