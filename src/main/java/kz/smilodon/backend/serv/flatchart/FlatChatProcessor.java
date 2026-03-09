package kz.smilodon.backend.serv.flatchart;

import kz.smilodon.backend.dto.FlatChartNodeDTO;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlatChatProcessor {

    private static final long SLICES_AMOUNT = 7L;

    public List<FlatChartNodeDTO> summarize(List<FlatChartNodeDTO> result) {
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
                .mapToLong(FlatChartNodeDTO::getCount)
                .sum();
        var othersSlice = new FlatChartNodeDTO("Остальные", totalOthersCount);
        mainSlices.add(othersSlice);

        return mainSlices;
    }
}
