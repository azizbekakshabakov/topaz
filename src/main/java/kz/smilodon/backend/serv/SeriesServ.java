package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.*;
import kz.smilodon.backend.entity.RangeDocumentStat;
import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import kz.smilodon.backend.enume.DateDetail;
import kz.smilodon.backend.repo.AnalyticsRepo;
import kz.smilodon.backend.entity.TwoFieldDocumentStat;
import kz.smilodon.backend.serv.flatchart.FlatChatProcessor;
import kz.smilodon.backend.serv.series.DateSeriesConverter;
import kz.smilodon.backend.serv.series.SeriesConverter;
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
    SeriesConverter seriesConverter;
    DateSeriesConverter dateSeriesConverter;
    FlatChatProcessor flatChatProcessor;

    public SeriesDTO getSeries(String firstField, String secondField, int entryAmount, FilterDTO filter) {
        List<TwoFieldDocumentStat> result = repo.aggregateBy( firstField, secondField, filter );
        return seriesConverter.convert( result, firstField, secondField, entryAmount );
    }

    public SeriesDTO getRangeSeries(String field, Integer entryAmount, DateDetail dateDetail, RangeFilterDTO filter) {
        List<RangeDocumentStat> result = repo.rangeAggregateBy( field, null, dateDetail, filter );
        return dateSeriesConverter.convert( result, field, "time", null );
    }

    public FlatChartDTO getFlatChart(String field, FilterDTO filter) {
        List<SingleFieldDocumentStat> result = repo.getGroupStats(field, filter);
        return new FlatChartDTO(field, flatChatProcessor.summarize(result));
    }
}
