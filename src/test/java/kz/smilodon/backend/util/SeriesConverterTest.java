package kz.smilodon.backend.util;

import kz.smilodon.backend.entity.DocumentStat;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SeriesConverterTest {

    @Test
    void convert() {
        var stats = List.of(
                new DocumentStat("русский", "Россия", 1L),
                new DocumentStat("русский", "Казахстан", 2L),
                new DocumentStat("английский", "США", 3L),
                new DocumentStat("английский", "Канада", 4L)
        );

        var result = SeriesConverter.convert(stats, "language", "country", 10);

        assertNotNull( result );
    }

}