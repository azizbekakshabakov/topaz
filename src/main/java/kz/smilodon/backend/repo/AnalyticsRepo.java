package kz.smilodon.backend.repo;

import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.entity.DocumentStat;
import kz.smilodon.backend.entity.RangeDocumentStat;

import java.util.List;

public interface AnalyticsRepo {

    List<DocumentStat> aggregateBy(String groupField1, String groupField2, FilterDTO filter);
    List<RangeDocumentStat> rangeAggregateBy(String groupField, String timeField, FilterDTO filter);

}
