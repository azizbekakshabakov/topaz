package kz.smilodon.backend;

import kz.smilodon.backend.documentload.FileAction;
import kz.smilodon.backend.util.FilePathReader;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Component
@ConditionalOnBooleanProperty("app.batch-loader.load-batches")
public class BatchLoader implements CommandLineRunner {

    final FilePathReader reader;
    final FileAction zipFileAction;
    @Value("${app.batch-loader.path}")
    String path;

    @Override
    public void run(String @NonNull ... args) throws Exception {
        log.info("Starting loading batches");

        reader.readAll( Path.of(path), ".zip", zipFileAction );

        log.info("Finished loading batches");
    }
}
