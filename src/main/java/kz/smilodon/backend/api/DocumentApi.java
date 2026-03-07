package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.DocumentAddDTO;
import kz.smilodon.backend.dto.DocumentReturnDTO;
import kz.smilodon.backend.mapper.DocumentMapper;
import kz.smilodon.backend.serv.DocumentServ;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RestController
public class DocumentApi {

    DocumentServ serv;
    DocumentMapper mapper;

    @PostMapping("/add")
    public DocumentReturnDTO addDocument(@RequestBody DocumentAddDTO document) {
        log.info("Saving doc {}", document);
        return serv.add( mapper.toModel(document) );
    }

    @GetMapping("/get-documents")
    public Page<DocumentReturnDTO> getDocuments(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        log.info("Getting documents; page {}; size {}", page, size);
        return serv.get( page, size );
    }

}
