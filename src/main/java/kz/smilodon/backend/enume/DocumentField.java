package kz.smilodon.backend.enume;

import kz.smilodon.backend.entity.Document;

import java.util.function.Function;

public enum DocumentField {

    TITLE(Document::getTitle),
    TEXT(Document::getText),
    SITE(Document::getSite),
    COUNTRY(Document::getCountry),
    LANGUAGE(Document::getLanguage);

    private final Function<Document, String> valueResolver;

    DocumentField(Function<Document, String> valueResolver) {
        this.valueResolver = valueResolver;
    }

    public String extractValue(Document doc) {
        return valueResolver.apply( doc );
    }

}
