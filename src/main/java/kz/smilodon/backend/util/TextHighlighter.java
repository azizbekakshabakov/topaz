package kz.smilodon.backend.util;

import kz.smilodon.backend.entity.Document;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class TextHighlighter {

    private static final String START_TAG = "<b>";
    private static final String END_TAG = "</b>";

    public static void highlightDocuments(List<Document> docs, String query) {
        try {
            for (Document doc : docs) {
                String text = doc.getText();
                String highlighted = highlightEveryOccurrence(query, text);
                doc.setText( highlighted );
            }
        } catch (Exception e) {
            log.error("failed to highlight; query - {}; docs - {}", query, docs, e);
        }
    }

    private static String highlightEveryOccurrence(String query, String text) {
        StringBuilder sb = new StringBuilder(text);
        int searchStartIdx = 0; // start searching from string start
        int foundIdx;
        foundIdx = sb.toString().toLowerCase().indexOf(query.toLowerCase(), searchStartIdx);
        while (foundIdx != -1) {
            int foundEndIdx = foundIdx + START_TAG.length() + query.length();
            highlightString(sb, foundIdx, foundEndIdx);
            searchStartIdx = foundEndIdx;
            foundIdx = sb.toString().toLowerCase().indexOf(query.toLowerCase(), searchStartIdx);
        }

        return sb.toString();
    }

    private static void highlightString(StringBuilder sb, int startIdx, int endIdx) {
        sb.insert(startIdx, "<b>");
        sb.insert(endIdx, "</b>");
    }
}