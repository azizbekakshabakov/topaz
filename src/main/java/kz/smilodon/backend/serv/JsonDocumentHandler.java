package kz.smilodon.backend.serv;

import kz.smilodon.backend.InsufficientDocumentException;
import kz.smilodon.backend.Main;
import kz.smilodon.backend.entity.Document;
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
import java.util.List;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class JsonDocumentHandler {

    ObjectMapper mapper;
    DocumentRepo documentRepo;

    public void handle(JsonNode jsonNode, Path filepath) {
        try {
            var documentEntity = parseDocument(jsonNode, filepath);
            saveDocumentInDB(documentEntity);
        } catch (InsufficientDocumentException ex) {
            log.error("Error processing document file:", ex);
        }
    }

    private Document parseDocument(JsonNode jsonNode, Path filepath) throws InsufficientDocumentException {
        var documentEntity = new Document();

        var title = jsonNode
                .path("title")
                .stringValue();
        documentEntity.setTitle(title);

        var url = jsonNode
                .path("url")
                .stringValue();
        documentEntity.setUrl(url);

        var published = jsonNode
                .path("published")
                .stringValue();
        documentEntity.setPublishedTimestamp(title);

        var site = jsonNode
                .path("thread")
                .path("site")
                .stringValue();
        throwIfNull(site, "site", filepath);

        var countryCode = jsonNode
                .path("thread")
                .path("country")
                .stringValue();
        throwIfNull(countryCode, "thread.country", filepath);
        var countryDisplayName = LocaleUtils.getDisplayCountry(countryCode, "ru");

        var language = jsonNode
                .path("language")
                .stringValue();
        throwIfNull(language, "language", filepath);
        var languageDisplayName = LocaleUtils.getDisplayLanguage(language, "ru")
                .orElseThrow(() -> new InsufficientDocumentException(language + " isn't found in locales map; filepath - " + filepath.toFile().getPath()));

        var categories = jsonNode.path("categories");
        var categoriesList = mapper.convertValue(categories, new TypeReference<List<String>>() {});
        Main.categories.addAll(categoriesList);
//        System.out.println( categories + " " + Thread.currentThread().getName() );

        return documentEntity;
    }
    private void throwIfNull(String str, String fieldName, Path filepath) throws InsufficientDocumentException {
        if (str == null)
            throw new InsufficientDocumentException(fieldName + " is null; filepath - " + filepath.toFile().getPath());
    }

    private void saveDocumentInDB(Document documentEntity) {
        documentRepo.save( documentEntity );
    }

}
