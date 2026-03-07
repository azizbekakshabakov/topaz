package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.DocumentReturnDTO;
import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.mapper.DocumentMapper;
import kz.smilodon.backend.repo.DocumentRepo;
import kz.smilodon.backend.util.PageCreator;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class DocumentServ {

    DocumentRepo repo;
    DocumentMapper mapper;

    public DocumentReturnDTO add(Document document) {
        document.setPublishedTimestamp( ZonedDateTime.now() );
        Document savedDocument = repo.save( document );
        return mapper.toReturnDTO( savedDocument );
    }

    public Page<DocumentReturnDTO> get(Integer page, Integer size) {
        PageRequest pageRequest = PageCreator.buildPageRequest(page, size);

        Page<Document> foundPage = repo.findAll(pageRequest);
        return foundPage.map(mapper::toReturnDTO);
    }

}
