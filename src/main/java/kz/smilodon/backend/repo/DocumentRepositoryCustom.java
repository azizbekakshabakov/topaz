package kz.smilodon.backend.repo;

import java.util.List;

public interface DocumentRepositoryCustom {

    List<DocumentStat> aggregateBy(String groupField1, String groupField2);

}
