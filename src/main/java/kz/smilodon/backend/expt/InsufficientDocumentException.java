package kz.smilodon.backend.expt;

public class InsufficientDocumentException extends Exception {
    public InsufficientDocumentException(String message) {
        super(message);
    }
}
