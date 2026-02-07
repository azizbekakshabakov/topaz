package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.repo.DocumentRepositoryCustom;
import kz.smilodon.backend.util.SeriesConverter;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RestController("/api/v1/chart")
public class ChartApi {

    DocumentRepositoryCustom repo;

    @GetMapping("/series")
    public void getSeries(String firstField, String secondField) {

        var result = repo.aggregateBy( firstField, secondField );
        SeriesDTO series = SeriesConverter.convert( result, firstField, secondField );
        var counts = SeriesConverter.sortByTotalCount(result);
    }

}
