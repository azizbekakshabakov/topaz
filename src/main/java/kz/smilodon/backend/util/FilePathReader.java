package kz.smilodon.backend.util;

import kz.smilodon.backend.documentload.FileAction;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

@Component
public class FilePathReader {

    public void readAllJson(Path rootDir, FileAction fileAction) {
        try (Stream<Path> paths = Files.walk(rootDir).parallel()) {
            paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".json"))
                    .forEach( fileAction::perform );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
