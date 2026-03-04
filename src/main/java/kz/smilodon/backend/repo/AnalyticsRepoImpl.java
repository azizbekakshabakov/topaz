package kz.smilodon.backend.repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Root;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.entity.DocumentStat;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnalyticsRepoImpl implements AnalyticsRepo {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<DocumentStat> aggregateBy(
            String groupField1,
            String groupField2
    ) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DocumentStat> cq = cb.createQuery(DocumentStat.class);
        Root<Document> root = cq.from(Document.class);

        // fields for analytics
        Path<String> field1 = root.get( groupField1 );
        Path<String> field2 = root.get( groupField2 );
//        Path<String> field1 = resolveField(root, groupField1);
//        Path<String> field2 = resolveField(root, groupField2);

        // SELECT new DocumentStat(field1, field2, count(*))
        cq.select(cb.construct(
                DocumentStat.class,
                field1,
                field2,
                cb.count(root)
        ));

        // WHERE country <> 'Соединенные Штаты'
//        cq.where(cb.notEqual(
//                root.get("country"),
//                "Соединенные Штаты"
//        ));

        // GROUP BY
        cq.groupBy(field1, field2);

        // ORDER BY
        cq.orderBy(
                cb.asc(field1),
                cb.asc(field2)
        );

        return em.createQuery(cq).getResultList();
    }

    /**
     * Whitelist allowed fields to prevent SQL injection
     */
    private Path<String> resolveField(Root<Document> root, String field) {
        return switch (field) {
            case "language" -> root.get("language");
            case "country"  -> root.get("country");
            case "site"     -> root.get("site");
            case "age"      -> root.get("age");
            default -> throw new IllegalArgumentException(
                    "Unsupported field: " + field
            );
        };
    }

}
