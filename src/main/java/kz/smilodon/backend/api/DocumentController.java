package kz.smilodon.backend.api;

import kz.smilodon.backend.dto.DocumentAddDTO;
import kz.smilodon.backend.dto.DocumentSavedDTO;
import kz.smilodon.backend.enumeration.Country;
import kz.smilodon.backend.serv.DocumentService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RestController
public class DocumentController {

    DocumentService documentService;

    @PostMapping("/add")
    public DocumentSavedDTO addDocument(@RequestBody DocumentAddDTO document) {
        var savedDoc = new DocumentSavedDTO();
        savedDoc.setCountryId(Country.USA);

        return savedDoc;

//        return documentService.add( document );
    }

}
