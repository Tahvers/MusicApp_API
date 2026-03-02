package com.musicapp.exception;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ApiErrorResponse {
    String message;
    List<FieldValidationError> errors;
}
