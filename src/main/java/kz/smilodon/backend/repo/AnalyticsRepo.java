package kz.smilodon.backend.repo;

import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import kz.smilodon.backend.entity.TwoFieldDocumentStat;
import kz.smilodon.backend.entity.RangeDocumentStat;
import kz.smilodon.backend.enume.DateDetail;

import java.util.List;

public interface AnalyticsRepo {

    List<TwoFieldDocumentStat> aggregateBy(String groupField1, String groupField2, FilterDTO filter);
    List<RangeDocumentStat> rangeAggregateBy(String groupField, String timeField, DateDetail dateDetail, FilterDTO filter);
    List<SingleFieldDocumentStat> getGroupStats(String field, FilterDTO filter);

}
