package com.musicapp.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FieldValidationError {
    String field;
    String error;
}
