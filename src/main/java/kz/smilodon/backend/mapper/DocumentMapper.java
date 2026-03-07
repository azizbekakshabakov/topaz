package kz.smilodon.backend.mapper;

import kz.smilodon.backend.dto.DocumentAddDTO;
import kz.smilodon.backend.dto.DocumentReturnDTO;
import kz.smilodon.backend.entity.Document;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentMapper {

    Document toModel(DocumentAddDTO document);
    DocumentReturnDTO toReturnDTO(Document document);

}
