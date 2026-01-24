package kz.smilodon.backend.documentload;

import kz.smilodon.backend.InsufficientDocumentException;
import kz.smilodon.backend.serv.JsonDocumentHandler;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipInputStream;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class ZipFileAction implements FileAction {

    ObjectMapper mapper;
    JsonDocumentHandler jsonDocumentHandler;

    @Override
    public void perform(Path filepath) {
        try (
                var fis = Files.newInputStream( filepath );
                var zis = new ZipInputStream(fis)
        ) {
            while ((zis.getNextEntry()) != null) {
                var baos = new ByteArrayOutputStream();
                zis.transferTo(baos);
                byte[] jsonBytes = baos.toByteArray();

                var jsonNode = mapper.readTree(jsonBytes);

                jsonDocumentHandler.handle(jsonNode, filepath);

//                dbModule.save(jsonNode);

                zis.closeEntry();
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}
