package kz.smilodon.backend;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Указанный URL уже существует")
public class UniqueFieldException extends RuntimeException {
    public UniqueFieldException(String message) {
        super(message);
    }

    public UniqueFieldException(Throwable ex) {
        super(ex);
    }
}
