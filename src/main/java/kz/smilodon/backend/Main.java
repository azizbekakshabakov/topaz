package kz.smilodon.backend;

import kz.smilodon.backend.documentload.FileAction;
import kz.smilodon.backend.util.FilePathReader;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class Main implements CommandLineRunner {

    FilePathReader reader;
    FileAction fileToDBAdder;

    @Override
    public void run(String... args) throws Exception {
        var path = Path.of("/home/aziz/Work/my_projects/topaz/data/Science and Technology_positive_20251228073517");

        reader.readAllJson( path, fileToDBAdder );
    }
}
