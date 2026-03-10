package kz.smilodon.backend.repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.entity.SingleFieldDocumentStat;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.entity.TwoFieldDocumentStat;
import kz.smilodon.backend.entity.RangeDocumentStat;
import kz.smilodon.backend.enume.DateDetail;
import kz.smilodon.backend.repo.criteria.FilterCriteriaBuilder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnalyticsRepoImpl implements AnalyticsRepo {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<TwoFieldDocumentStat> aggregateBy(
            String groupField1,
            String groupField2,
            FilterDTO filter
    ) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TwoFieldDocumentStat> cq = cb.createQuery(TwoFieldDocumentStat.class);
        Root<Document> root = cq.from(Document.class);

        // fields for analytics
        Path<String> field1 = root.get( groupField1 );
        Path<String> field2 = root.get( groupField2 );
        Expression<Integer> field = null;

        // SELECT new DocumentStat(field1, field2, count(*))
        cq.select(cb.construct(
                TwoFieldDocumentStat.class,
                field1,
                field2,
                cb.count(root)
        ));

        // WHERE country <> 'Соединенные Штаты'
//        cq.where(cb.notEqual(
//                root.get("country"),
//                "Соединенные Штаты"
//        ));
        cq.where(
                FilterCriteriaBuilder.createPredicate(root, cb, filter)
        );

        // GROUP BY
        cq.groupBy(field1, field2);

        // ORDER BY
        cq.orderBy(
                cb.asc(field1),
                cb.asc(field2)
        );

        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RangeDocumentStat> rangeAggregateBy(String groupField, String timeField, DateDetail dateDetail, FilterDTO filter) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RangeDocumentStat> cq = cb.createQuery(RangeDocumentStat.class);
        Root<Document> root = cq.from(Document.class);

        // fields for analytics
        Path<String> field1 = root.get( groupField );
//        Path<String> field2 = root.get( timeField );
        Expression<String> timeExpr =
                cb.function("date_trunc", String.class, cb.literal( dateDetail.getJpaName() ), root.get("publishedTimestamp"));

        // SELECT new DocumentStat(field1, field2, count(*))
        cq.select(cb.construct(
                RangeDocumentStat.class,
                timeExpr,
                field1,
                cb.count(root)
        ));

        // WHERE country <> 'Соединенные Штаты'
//        cq.where(cb.notEqual(
//                root.get("country"),
//                "Соединенные Штаты"
//        ));
        cq.where(
                FilterCriteriaBuilder.createPredicate(root, cb, filter)
        );

        // GROUP BY
        cq.groupBy(field1, timeExpr);

        // ORDER BY
        cq.orderBy(
                cb.asc(field1),
                cb.asc(timeExpr)
        );

        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<SingleFieldDocumentStat> getGroupStats(String field, FilterDTO filter) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<SingleFieldDocumentStat> cq = cb.createQuery(SingleFieldDocumentStat.class);
        Root<Document> root = cq.from(Document.class);

        // fields for analytics
        Path<String> fieldPath = root.get( field );

        // SELECT new DocumentStat(field1, field2, count(*))
        cq.select(cb.construct(
                SingleFieldDocumentStat.class,
                fieldPath,
                cb.count(root)
        ));

        // WHERE country <> 'Соединенные Штаты'
//        cq.where(cb.notEqual(
//                root.get("country"),
//                "Соединенные Штаты"
//        ));
        cq.where(
                FilterCriteriaBuilder.createPredicate(root, cb, filter)
        );

        // GROUP BY
        cq.groupBy(fieldPath);

        // ORDER BY
        cq.orderBy(cb.asc(fieldPath));

        return em.createQuery(cq).getResultList();
    }

}
