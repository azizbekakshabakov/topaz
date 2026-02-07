package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.serv.SeriesServ;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RestController("/api/v1/chart")
public class ChartApi {

    SeriesServ serv;

    @GetMapping("/series")
    public SeriesDTO getSeries(String firstField, String secondField) {
        return serv.getSeries(firstField, secondField);
    }

}
