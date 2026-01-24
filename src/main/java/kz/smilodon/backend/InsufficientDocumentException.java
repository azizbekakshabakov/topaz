package kz.smilodon.backend;

public class InsufficientDocumentException extends Exception {
    public InsufficientDocumentException(String message) {
        super(message);
    }
}
