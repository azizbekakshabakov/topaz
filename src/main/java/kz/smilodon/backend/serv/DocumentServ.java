package kz.smilodon.backend.serv;

import kz.smilodon.backend.UniqueFieldException;
import kz.smilodon.backend.dto.DocumentReturnDTO;
import kz.smilodon.backend.dto.FilterDTO;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.mapper.DocumentMapper;
import kz.smilodon.backend.repo.DocumentRepo;
import kz.smilodon.backend.repo.spec.DocumentSpec;
import kz.smilodon.backend.util.PageCreator;
import kz.smilodon.backend.util.TextHighlighter;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class DocumentServ {

    DocumentRepo repo;
    DocumentMapper mapper;

    public DocumentReturnDTO add(Document document) {
        document.setPublishedTimestamp( ZonedDateTime.now() );
        try {
            Document savedDocument = repo.save(document);

            return mapper.toReturnDTO( savedDocument );
        } catch (DataIntegrityViolationException ex) {
            log.error("Key constraint", ex);
            throw new UniqueFieldException(ex);
        }
    }

    public Page<DocumentReturnDTO> get(Integer page, Integer size, FilterDTO filter) {
        PageRequest pageRequest = PageCreator.buildPageRequest(page, size);

        Specification<Document> spec = new DocumentSpec( filter );

        Page<Document> foundPage = repo.findAll(spec, pageRequest);

        if (filter != null && filter.getTitleText() != null && !filter.getTitleText().isBlank())
            TextHighlighter.highlightDocuments(foundPage.toList(), filter.getTitleText());

        return foundPage.map(mapper::toReturnDTO);
    }

    public Long getCount() {
        return repo.count();
    }

    public Long getCountFilter(String filter) {
        return repo.countByTextLikeIgnoreCase( "%" + filter + "%" );
    }

}
