package tn.iit.library.loan.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ServiceErrorHandler {
    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> unavailable(ServiceUnavailableException ex) {
        return ResponseEntity.status(503).body(new ErrorResponse(503, ex.getMessage()));
    }
}