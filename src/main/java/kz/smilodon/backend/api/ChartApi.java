package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.serv.SeriesServ;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/api/v1/chart")
@RestController
public class ChartApi {

    SeriesServ serv;

    @GetMapping("/series")
    public SeriesDTO getSeries(
            @RequestParam("first_field") String firstField,
            @RequestParam("second_field") String secondField,
            @RequestParam("entry_amount") Integer entryAmount
    ) {
        return serv.getSeries(firstField, secondField, entryAmount);
    }

}
