package kz.smilodon.backend.serv;

import kz.smilodon.backend.dto.DocumentAddDTO;
import kz.smilodon.backend.dto.DocumentSavedDTO;
import org.springframework.stereotype.Service;

@Service
public class DocumentService {

    public DocumentSavedDTO add(DocumentAddDTO document) {
        // save to ES


        return null /*savedDocument*/;
    }

}
