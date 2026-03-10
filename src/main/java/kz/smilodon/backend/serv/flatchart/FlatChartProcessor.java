package kz.smilodon.backend.serv.flatchart;

import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlatChartProcessor {

    private static final long SLICES_AMOUNT = 7L;

    public List<SingleFieldDocumentStat> summarize(List<SingleFieldDocumentStat> result) {
        var sorted = result.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        var mainSlices = sorted.stream()
                .limit(SLICES_AMOUNT)
                .collect(Collectors.toList());
        var otherSlices = sorted.stream()
                .skip(SLICES_AMOUNT)
                .toList();
        Long totalOthersCount = otherSlices.stream()
                .mapToLong(SingleFieldDocumentStat::getCount)
                .sum();
        var othersSlice = new SingleFieldDocumentStat("Остальные", totalOthersCount);
        mainSlices.add(othersSlice);

        return mainSlices;
    }
}
