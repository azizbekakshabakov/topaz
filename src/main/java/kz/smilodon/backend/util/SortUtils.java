package kz.smilodon.backend.util;

import kz.smilodon.backend.entity.RangeDocumentStat;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SortUtils {

    public static List<String> sortDateFieldByTotalCount(
            List<RangeDocumentStat> stats
    ) {
        Set<LocalDate> dates = new LinkedHashSet<>();
        for (var stat : stats) dates.add( stat.getDate() );

        return dates.stream()
                .sorted()
                .map(LocalDate::toString)
                .toList();
    }

}
