package org.example.raulcruzfinalprojecthexagonal.exception;

import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {
    @ExceptionHandler(EmailAreadyExistsException.class)
    public ResponseEntity<CustomError> handleEmailAreadyExistsException(EmailAreadyExistsException ex) {
        return new ResponseEntity<>(new CustomError(409, ex.getMessage()), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(EmailNotValidException.class)
    public ResponseEntity<CustomError> handleEmailNotValidException(EmailNotValidException ex) {
        return new ResponseEntity<>(new CustomError(422, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<CustomError> handleInvalidPasswordException(InvalidPasswordException ex) {
        return new ResponseEntity<>(new CustomError(422, ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<CustomError> handleUserNotFoundException(UserNotFoundException ex) {
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidFullnameException.class)
    public ResponseEntity<CustomError> handleUserNotFoundException(InvalidFullnameException ex) {
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ForbiddenOperationException.class)
    public ResponseEntity<CustomError> handleForbiddenOperationException(ForbiddenOperationException ex) {
        return new ResponseEntity<>(new CustomError(403, ex.getMessage()), HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(EntityNotFound.class)
    public ResponseEntity<CustomError> handleEntityNotFound(EntityNotFound ex) {
        return new ResponseEntity<>(new CustomError(404, ex.getMessage()), HttpStatus.NOT_FOUND);
    }
}
