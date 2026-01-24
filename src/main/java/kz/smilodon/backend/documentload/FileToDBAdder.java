package kz.smilodon.backend.documentload;

import kz.smilodon.backend.InsufficientDocumentException;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.repo.DocumentRepo;
import kz.smilodon.backend.util.LocaleUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.Optional;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class FileToDBAdder implements FileAction {

    ObjectMapper mapper;
    DocumentRepo documentRepo;

    @Override
    public void perform(Path filepath) {
        try {
            var jsonNode = parseJsonNodeFromFilepath(filepath);

            var documentEntity = parseDocument(jsonNode, filepath);

//        saveDocumentInDB( documentEntity );
        } catch (InsufficientDocumentException ex) {
            log.error("Error processing document file:", ex);
        }
    }
    private JsonNode parseJsonNodeFromFilepath(Path filepath) {
        var file = filepath.toFile();

        return mapper.readTree( file );
    }
    private Document parseDocument(JsonNode jsonNode, Path filepath) throws InsufficientDocumentException {
        var documentEntity = new Document();

        var title = jsonNode
                .path("title")
                .stringValue();

        var url = jsonNode
                .path("url")
                .stringValue();

        var published = jsonNode
                .path("published")
                .stringValue();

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
//        System.out.println( categories + " " + Thread.currentThread().getName() );

        return null;
    }
    private void throwIfNull(String str, String fieldName, Path filepath) throws InsufficientDocumentException {
        if (str == null)
            throw new InsufficientDocumentException(fieldName + " is null; filepath - " + filepath.toFile().getPath());
    }
    private void saveDocumentInDB(Document documentEntity) {
        documentRepo.save( documentEntity );
    }

}
