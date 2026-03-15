package kz.smilodon.backend.api;

import jakarta.validation.Valid;
import kz.smilodon.backend.dto.DocumentAddDTO;
import kz.smilodon.backend.dto.DocumentReturnDTO;
import kz.smilodon.backend.dto.FilterDTO;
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
@RequestMapping("/api/v1/document")
@RestController
public class DocumentApi {

    DocumentServ serv;
    DocumentMapper mapper;

    @PostMapping("/add")
    public DocumentReturnDTO addDocument(@RequestBody @Valid DocumentAddDTO document) {
        log.info("Saving doc {}", document);
        return serv.add( mapper.toModel(document) );
    }

    @PostMapping("/get")
    public Page<DocumentReturnDTO> getDocuments(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestBody(required = false) FilterDTO filter
    ) {
        log.info("Getting documents; page {}; size {}", page, size);
        return serv.get( page, size, filter );
    }

    @GetMapping("/count")
    public Long getCount() {
        return serv.getCount()/* * 10 + (long) (Math.random()*10 % 10)*/;
    }

    @GetMapping("/count-filter")
    public Long getCountFilter(@RequestParam String filter) {
        return serv.getCountFilter( filter );
    }

}
