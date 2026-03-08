package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.dto.SeriesDTO;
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
        log.info("Got a request");
        return serv.getSeries(firstField, secondField, entryAmount, filter);
    }

}
