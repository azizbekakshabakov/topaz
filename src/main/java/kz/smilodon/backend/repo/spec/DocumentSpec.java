package kz.smilodon.backend.repo.spec;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.enume.DocumentField;
import kz.smilodon.backend.repo.criteria.FilterCriteriaBuilder;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class DocumentSpec implements Specification<Document> {

    FilterDTO filter;

    @Override
    public Predicate toPredicate(
            @NonNull Root<Document> root,
            @NonNull CriteriaQuery<?> query,
            @NonNull CriteriaBuilder cb
    ) {
        return FilterCriteriaBuilder.createPredicate( root, cb, filter );
    }


}
