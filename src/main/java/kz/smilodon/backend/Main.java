package kz.smilodon.backend;

import kz.smilodon.backend.documentload.FileAction;
import kz.smilodon.backend.util.FilePathReader;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Component
public class Main implements CommandLineRunner {

    FilePathReader reader;
    FileAction zipFileAction;
    public static Set<String> categories = Collections.synchronizedSet(new HashSet<>());

    @Override
    public void run(String... args) throws Exception {
        var path = Path.of("/home/aziz/Work/my_projects/topaz/full_data");
//        var path = Path.of("/home/aziz/Work/my_projects/topaz/data");
//        var path = Path.of("/home/aziz/Work/my_projects/topaz/data/Science and Technology_positive_20251228073517");

        reader.readAll( path, ".zip", zipFileAction );

        System.out.println(categories);
    }
}
