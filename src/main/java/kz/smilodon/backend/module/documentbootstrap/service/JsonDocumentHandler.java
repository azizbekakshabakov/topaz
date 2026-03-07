package kz.smilodon.backend.module.documentbootstrap.service;

import jakarta.transaction.Transactional;
import kz.smilodon.backend.module.documentbootstrap.expt.InsufficientDocumentException;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.module.documentbootstrap.map.CategoryTranslations;
import kz.smilodon.backend.repo.DocumentRepo;
import kz.smilodon.backend.util.LocaleUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class JsonDocumentHandler {

    ObjectMapper mapper;
    DocumentRepo documentRepo;

    @Transactional
    public void handle(JsonNode jsonNode, Path filepath) {
        try {
            var documentEntity = parseDocument(jsonNode, filepath);
            Thread.ofVirtual().start(() -> saveDocumentInDB(documentEntity));
        } catch (InsufficientDocumentException ex) {
            log.trace("Error processing document file:", ex);
        } catch (Exception ex) {
            log.error("Couldn't process document", ex);
        }
    }

    private Document parseDocument(JsonNode jsonNode, Path filepath) throws InsufficientDocumentException {
        var documentEntity = new Document();

        var text = jsonNode
                .path("text")
                .stringValue();
        throwIfNull(text, "text", filepath);
        documentEntity.setText(text);

        var title = jsonNode
                .path("title")
                .stringValue();
        throwIfNull(title, "title", filepath);
        documentEntity.setTitle(title);

        var url = jsonNode
                .path("url")
                .stringValue();
        throwIfNull(url, "url", filepath);
        documentEntity.setUrl(url);

        var published = jsonNode
                .path("published")
                .stringValue();
        throwIfNull(published, "published", filepath);
        var parsedDateTime = ZonedDateTime.parse(published);
        documentEntity.setPublishedTimestamp( parsedDateTime );

        var site = jsonNode
                .path("thread")
                .path("site")
                .stringValue();
        throwIfNull(site, "site", filepath);
        documentEntity.setSite( site );

        var countryCode = jsonNode
                .path("thread")
                .path("country")
                .stringValue();
        throwIfNull(countryCode, "thread.country", filepath);
        var countryDisplayName = LocaleUtils.getDisplayCountry(countryCode, "ru");
        documentEntity.setCountry( countryDisplayName );

        var language = jsonNode
                .path("language")
                .stringValue();
        throwIfNull(language, "language", filepath);
        if (language.equals("chineset") || language.equals("chinese")) throw new InsufficientDocumentException("rejecting chinese document");
        var languageDisplayName = LocaleUtils.getDisplayLanguage(language, "ru")
                .orElseThrow(() -> new InsufficientDocumentException(language + " isn't found in locales map; filepath - " + filepath.toFile().getPath()));
        documentEntity.setLanguage( languageDisplayName );

        var categoriesNode = jsonNode.path("categories");
        var parsedCategories = parseCategories( categoriesNode );
        documentEntity.setCategories( parsedCategories );

        return documentEntity;
    }
    private void throwIfNull(String str, String fieldName, Path filepath) throws InsufficientDocumentException {
        if (str == null)
            throw new InsufficientDocumentException(fieldName + " is null; filepath - " + filepath.toFile().getPath());
    }

    private List<String> parseCategories(JsonNode categoriesNode) {
        var categoriesList = mapper.convertValue(categoriesNode, new TypeReference<List<String>>() {});

        // translation to Russian
        return categoriesList.stream()
                .map( s -> {
                    var translation = CategoryTranslations.MAP.get(s);
                    if (translation == null) System.out.println(s);
                    return translation;
                } )
                .collect(Collectors.toList());
    }

    private void saveDocumentInDB(Document documentEntity) {
        documentRepo.save( documentEntity );
    }

}
