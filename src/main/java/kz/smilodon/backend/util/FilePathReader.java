package kz.smilodon.backend.util;

import kz.smilodon.backend.module.documentbootstrap.FileAction;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

@Component
public class FilePathReader {

    public void readAll(Path rootDir, String fileExtension, FileAction fileAction) {
        try (Stream<Path> paths = Files.walk(rootDir).parallel()) {
            paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith( fileExtension ))
                    .forEach( fileAction::perform );
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}
