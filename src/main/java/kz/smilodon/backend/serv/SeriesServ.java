package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.SeriesDTO;
import kz.smilodon.backend.repo.DocumentRepositoryCustom;
import kz.smilodon.backend.repo.DocumentStat;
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

    DocumentRepositoryCustom repo;

    public void getSeries(String firstField, String secondField) {

        List<DocumentStat> result = repo.aggregateBy( firstField, secondField );
        SeriesDTO series = SeriesConverter.convert( result, firstField, secondField );
//        var counts = SeriesConverter.sortByTotalCount(result);
    }

}
