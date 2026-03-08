package kz.smilodon.backend.util;

import kz.smilodon.backend.entity.Document;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class TextHighlighter {

    private static final String START_TAG = "<b>";
    private static final String END_TAG = "</b>";

    public static void highlightDocuments(List<Document> docs, String query) {
        query = query.toLowerCase();
        try {
            for (Document doc : docs) {
                String title = doc.getTitle();
                String highlightedTitle = highlightEveryOccurrence(query, title);
                doc.setTitle( highlightedTitle );

                String text = doc.getText();
                String highlightedText = highlightEveryOccurrence(query, text);
                doc.setText( highlightedText );
            }
        } catch (Exception e) {
            log.error("failed to highlight; query - {}; docs - {}", query, docs, e);
        }
    }

    private static String highlightEveryOccurrence(String query, String text) {
        StringBuilder sb = new StringBuilder(text);
        text = text.toLowerCase();
        int searchStartIdx = 0; // start searching from string start
        int foundIdx;
        int offset = 0; // offset for tags
        foundIdx = findOccurrence(query, text, searchStartIdx);
        while (foundIdx != -1) {
            int foundEndIdx = foundIdx + query.length();
            highlightString(
                    sb,
                    foundIdx + offset,
                    foundEndIdx + offset + START_TAG.length()
            );
            searchStartIdx = foundEndIdx;
            foundIdx = findOccurrence(query, text, searchStartIdx);

            offset += getOffset();
        }

        return sb.toString();
    }

    private static int getOffset() {
        return START_TAG.length() + END_TAG.length();
    }

    private static int findOccurrence(String query, String text, int searchStartIdx) {
        return text.indexOf(query, searchStartIdx);
    }

    private static void highlightString(StringBuilder sb, int startIdx, int endIdx) {
        sb.insert(startIdx, START_TAG);
        sb.insert(endIdx, END_TAG);
    }
}