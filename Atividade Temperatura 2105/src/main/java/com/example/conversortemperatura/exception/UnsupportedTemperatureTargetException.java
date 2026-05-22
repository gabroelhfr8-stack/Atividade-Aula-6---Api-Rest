package com.example.conversortemperatura.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UnsupportedTemperatureTargetException extends RuntimeException {

    public UnsupportedTemperatureTargetException(String message) {
        super(message);
    }
}
