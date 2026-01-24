package kz.smilodon.backend.documentload;

import kz.smilodon.backend.InsufficientDocumentException;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.repo.DocumentRepo;
import kz.smilodon.backend.serv.JsonDocumentHandler;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class JsonFileAction implements FileAction {

    ObjectMapper mapper;
    DocumentRepo documentRepo;
    JsonDocumentHandler jsonDocumentHandler;

    @Override
    public void perform(Path filepath) {
        var jsonNode = parseJsonNodeFromFilepath(filepath);
        jsonDocumentHandler.handle(jsonNode, filepath);
    }
    private JsonNode parseJsonNodeFromFilepath(Path filepath) {
        var file = filepath.toFile();

        return mapper.readTree( file );
    }

}
