package kz.smilodon.backend.serv;

import kz.smilodon.backend.entity.Document;
import kz.smilodon.backend.enume.DocumentField;
import kz.smilodon.backend.repo.DocumentRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DistinctValuesServTest {

    private static final List<Document> DOC_MOCKS = initDocMocks();
    private static List<Document> initDocMocks() {
        var doc1 = new Document();
        doc1.setTitle("a title about Cole");
        doc1.setText("Cole Yeagher");

        var doc2 = new Document();
        doc2.setTitle("same old fisher title");
        doc2.setText("a fisher text");

        var doc3 = new Document();
        doc3.setTitle("a title about Cole");
        doc3.setText("a fisher text");

        return List.of( doc1, doc2, doc3 );
    }

    @Mock
    DocumentRepo docRepo;

    @InjectMocks
    DistinctValuesServ serv;

    @Test
    public void test() {
        when(docRepo.findAllBy()).thenAnswer(_ -> DOC_MOCKS.stream());

        Map<DocumentField, Set<String>> result = serv.getDistinctValues( List.of(DocumentField.TITLE, DocumentField.TEXT) );

        assertEquals( 2, result.get(DocumentField.TITLE).size() ); // a title about Cole; a title about Cole
        assertEquals( 2, result.get(DocumentField.TEXT).size() ); // Cole Yeagher; a fisher text
    }

}