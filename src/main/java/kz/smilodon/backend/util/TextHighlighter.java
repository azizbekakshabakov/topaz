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
        String lowercaseText = text.toLowerCase();
        int searchStartIdx = 0; // start searching from string start
        int foundIdx;
        int offset = 0;
        foundIdx = find(query, lowercaseText, searchStartIdx);
        while (foundIdx != -1) {
            int foundEndIdx = foundIdx + query.length();
            highlightString(sb, foundIdx + offset, foundEndIdx + offset + START_TAG.length());
            searchStartIdx = foundEndIdx;
            foundIdx = find(query, lowercaseText, searchStartIdx);

            offset += START_TAG.length() + END_TAG.length();
        }

        return sb.toString();
    }

    private static int find(String query, StringBuilder sb, int searchStartIdx) {
        return sb.toString().toLowerCase().indexOf(query.toLowerCase(), searchStartIdx);
    }
    private static int find(String query, String text, int searchStartIdx) {
        return text.indexOf(query, searchStartIdx);
    }

    private static void highlightString(StringBuilder sb, int startIdx, int endIdx) {
        sb.insert(startIdx, START_TAG);
        sb.insert(endIdx, END_TAG);
    }
}