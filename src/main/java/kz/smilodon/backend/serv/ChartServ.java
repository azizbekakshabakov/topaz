package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.*;
import kz.smilodon.backend.entity.RangeDocumentStat;
import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import kz.smilodon.backend.enume.DateDetail;
import kz.smilodon.backend.module.forecast.Forecaster;
import kz.smilodon.backend.repo.AnalyticsRepo;
import kz.smilodon.backend.entity.TwoFieldDocumentStat;
import kz.smilodon.backend.serv.flatchart.FlatChartProcessor;
import kz.smilodon.backend.serv.series.DateSeriesConverter;
import kz.smilodon.backend.serv.series.SeriesConverter;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class ChartServ {

    AnalyticsRepo repo;
    SeriesConverter seriesConverter;
    DateSeriesConverter dateSeriesConverter;
    FlatChartProcessor flatChartProcessor;
    ForecastServ forecastServ;

    public SeriesDTO getSeries(String firstField, String secondField, int entryAmount, FilterDTO filter) {
        List<TwoFieldDocumentStat> result = repo.aggregateBy( firstField, secondField, filter );
        return seriesConverter.convert( result, firstField, secondField, entryAmount );
    }

    public SeriesDTO getRangeSeries(String field, Integer entryAmount, DateDetail dateDetail, Boolean includeOthers, RangeFilterDTO filter) {
        List<RangeDocumentStat> stats = repo.rangeAggregateBy( field, null, dateDetail, filter );
        SeriesDTO series = dateSeriesConverter.convert( stats, field, "time", null, includeOthers );
        forecastServ.addForecast( series, dateDetail );
        return series;
    }

    public FlatChartSeriesDTO getFlatChartSeries(String field, FilterDTO filter, int entryAmount, Boolean includeOthers) {
        List<SingleFieldDocumentStat> result = repo.getGroupStats(field, filter);
        return new FlatChartSeriesDTO(field, flatChartProcessor.summarize(result, entryAmount, includeOthers));
    }

    public FlatChartNodesDTO getFlatChartNodes(String field, FilterDTO filter, int entryAmount, Boolean includeOthers) {
        List<SingleFieldDocumentStat> result = repo.getGroupStats(field, filter);
        return new FlatChartNodesDTO(field, flatChartProcessor.summarize(result, entryAmount, includeOthers));
    }

}
