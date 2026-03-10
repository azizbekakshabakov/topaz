package kz.smilodon.backend.util;

import kz.smilodon.backend.entity.TwoFieldDocumentStat;
import kz.smilodon.backend.serv.series.SeriesConverter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SeriesConverterTest {

    static final SeriesConverter SERIES_CONVERTER = new SeriesConverter();

    @Test
    void convert() {
        var stats = List.of(
                new TwoFieldDocumentStat("русский", "Россия", 1L),
                new TwoFieldDocumentStat("русский", "Казахстан", 2L),
                new TwoFieldDocumentStat("английский", "США", 3L),
                new TwoFieldDocumentStat("английский", "Канада", 4L)
        );

        var result = SERIES_CONVERTER.convert(stats, "language", "country", 10);

        assertNotNull( result );
    }

}