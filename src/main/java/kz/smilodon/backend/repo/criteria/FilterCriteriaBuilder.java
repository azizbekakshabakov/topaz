package kz.smilodon.backend.repo.criteria;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.enume.DocumentField;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

public class FilterCriteriaBuilder {

    public static Predicate createPredicate(
            Root<Document> root,
            CriteriaBuilder cb,
            FilterDTO filter
    ) {
        if (filter == null) return cb.conjunction();
        List<Predicate> predicates = new ArrayList<>();

        String titleTextQuery = filter.getTitleText();
        if (titleTextQuery != null && !titleTextQuery.isBlank()) {
            predicates.add(getPredicateForFulltextSearch(root, cb, DocumentField.TITLE, titleTextQuery));
            predicates.add(getPredicateForFulltextSearch(root, cb, DocumentField.TEXT, titleTextQuery));
        }

        if (predicates.isEmpty()) return cb.conjunction();

        return cb.or( predicates.toArray(new Predicate[0]) );
    }

    private static Predicate getPredicateForFulltextSearch(
            Root<Document> root,
            CriteriaBuilder cb,
            DocumentField docField,
            String fieldValue
    ) {
        return cb.like(
                cb.lower(root.get(docField.getTableColumnName())),
                "%" + fieldValue.toLowerCase() + "%"
        );
    }

}
