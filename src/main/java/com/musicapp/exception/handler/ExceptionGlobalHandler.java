package com.musicapp.exception.handler;

import com.musicapp.exception.ApiErrorResponse;
import com.musicapp.exception.FieldValidationError;
import com.musicapp.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ExceptionGlobalHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiErrorResponse handlerValidationException(MethodArgumentNotValidException ex){
        ApiErrorResponse response = new ApiErrorResponse();
        response.setMessage("Validation failed");

        List<FieldValidationError> validationErrorList = new ArrayList<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            FieldValidationError fieldValidationError = new FieldValidationError();

            fieldValidationError.setField(fieldError.getField());
            fieldValidationError.setError(fieldError.getDefaultMessage());

            validationErrorList.add(fieldValidationError);
        }

        response.setErrors(validationErrorList);

        return response;
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ApiErrorResponse resourceNotFoundValidation (ResourceNotFoundException ex){
        ApiErrorResponse response = new ApiErrorResponse();
        response.setMessage(ex.getMessage());

        return response;
    }

}
