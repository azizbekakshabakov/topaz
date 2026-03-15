package kz.smilodon.backend.serv.flatchart;

import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlatChartProcessor {

    public List<SingleFieldDocumentStat> summarize(List<SingleFieldDocumentStat> result, int entryAmount, Boolean includeOthers) {
        var sorted = result.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        var mainSlices = sorted.stream()
                .limit( entryAmount )
                .collect(Collectors.toList());
        if (includeOthers) {
            var otherSlices = sorted.stream()
                    .skip(entryAmount)
                    .toList();
            Long totalOthersCount = otherSlices.stream()
                    .mapToLong(SingleFieldDocumentStat::getCount)
                    .sum();
            var othersSlice = new SingleFieldDocumentStat("Остальные", totalOthersCount);
            mainSlices.add(othersSlice);
        }

        return mainSlices;
    }
}
