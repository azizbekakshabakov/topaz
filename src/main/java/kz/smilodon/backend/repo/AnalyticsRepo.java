package kz.smilodon.backend.repo;

import kz.smilodon.backend.entity.DocumentStat;

import java.util.List;

public interface AnalyticsRepo {

    List<DocumentStat> aggregateBy(String groupField1, String groupField2);

}
