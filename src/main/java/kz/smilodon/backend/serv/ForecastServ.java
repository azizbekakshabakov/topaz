package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.NodeDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.enume.DateDetail;
import kz.smilodon.backend.module.forecast.Forecaster;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Service
public class ForecastServ {

    static int PERIODS = 5;

    Forecaster forecaster;

    public void addForecast(SeriesDTO series, DateDetail dateDetail) {
        addForecastDates(series, dateDetail);
        addForecastCounts( series.getNodes() );
    }

    private static void addForecastDates(SeriesDTO series, DateDetail dateDetail) {
        List<String> dates = series.getFieldValues();
        LocalDate lastDate = LocalDate.parse( dates.getLast() );
        for (int i = 0; i < PERIODS; i++) {
            lastDate = lastDate.plus(1, dateDetail.getChronoUnit());
            dates.add( lastDate.toString() );
        }
    }

    private void addForecastCounts(List<NodeDTO> nodes) {
        List<Long> futureCounts;
        for (NodeDTO node : nodes) {
            List<Long> counts = node.getSeriesCounts();
            futureCounts = forecaster.forecast(counts, PERIODS);
            counts.addAll( futureCounts );
        }
    }

}
