package kz.smilodon.backend.serv;

import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.enume.DocumentField;
import kz.smilodon.backend.repo.DocumentRepo;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Stream;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class DistinctValuesServ {

    DocumentRepo docRepo;

    public Map<DocumentField, Set<String>> getDistinctValues(List<DocumentField> neededFields) {
        Map<DocumentField, Set<String>> distinctValues = createDistinctValesMap(neededFields);

        try (Stream<Document> stream = docRepo.findAllBy()) { // TODO take only columns specified in List<DocumentField> neededFields
            stream.forEach(doc ->
                    putDocumentFieldsToMap( neededFields, doc, distinctValues ));
        }

        return distinctValues;
    }

    private static void putDocumentFieldsToMap(List<DocumentField> neededFields, Document doc, Map<DocumentField, Set<String>> distinctValues) {
        for (DocumentField neededField : neededFields) {
            String docFieldValue = neededField.extractValue( doc );
            distinctValues
                    .get( neededField )
                    .add( docFieldValue );
        }
    }

    private static Map<DocumentField, Set<String>> createDistinctValesMap(List<DocumentField> neededFields) {
        Map<DocumentField, Set<String>> distinctValues = new HashMap<>();
        for (DocumentField neededField : neededFields) distinctValues.put(neededField, new HashSet<>());
        return distinctValues;
    }

}
