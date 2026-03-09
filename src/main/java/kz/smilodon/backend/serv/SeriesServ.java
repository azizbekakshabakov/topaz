package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.dto.RangeFilterDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.entity.RangeDocumentStat;
import kz.smilodon.backend.repo.AnalyticsRepo;
import kz.smilodon.backend.entity.DocumentStat;
import kz.smilodon.backend.repo.DocumentRepo;
import kz.smilodon.backend.util.SeriesConverter;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class SeriesServ {

    AnalyticsRepo repo;

    public SeriesDTO getSeries(String firstField, String secondField, int entryAmount, FilterDTO filter) {
        List<DocumentStat> result = repo.aggregateBy( firstField, secondField, filter );
        return SeriesConverter.convert( result, firstField, secondField, entryAmount );
    }

    public SeriesDTO getRangeSeries(String field, Integer entryAmount, RangeFilterDTO filter) {
//        List<RangeDocumentStat> result = repo.rangeAggregateBy( field, null, filter );
//        return SeriesConverter.convert( result, field, "time", entryAmount );
        return null;
    }
}
