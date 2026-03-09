package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.dto.FlatChartDTO;
import kz.smilodon.backend.dto.RangeFilterDTO;
import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.enume.DateDetail;
import kz.smilodon.backend.serv.SeriesServ;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/api/v1/chart")
@RestController
public class ChartApi {

    SeriesServ serv;

    @PostMapping("/series")
    public SeriesDTO getSeries(
            @RequestParam("first_field") String firstField,
            @RequestParam("second_field") String secondField,
            @RequestParam("entry_amount") Integer entryAmount,
            @RequestBody(required = false) FilterDTO filter
    ) {
        log.info("Got a chart request; fields - {}, {}", firstField, secondField);
        return serv.getSeries(firstField, secondField, entryAmount, filter);
    }

    @PostMapping("/range-series")
    public SeriesDTO getRangeSeries(
            @RequestParam String field,
            @RequestParam("entry_amount") Integer entryAmount,
            @RequestParam("date_detail") DateDetail dateDetail,
            @RequestBody(required = false) RangeFilterDTO filter
    ) {
        log.info("Got a range chart request; field - {}; range - {}", field, filter);
        return serv.getRangeSeries(field, entryAmount, dateDetail, filter);
    }

    @PostMapping("/flat-chart")
    public FlatChartDTO getFlatChart(
            @RequestParam String field,
            @RequestBody(required = false) FilterDTO filter
    ) {
        log.info("Got a flat chart request; field - {}; filter - {}", field, filter);
        return serv.getFlatChart(field, filter);
    }

}
