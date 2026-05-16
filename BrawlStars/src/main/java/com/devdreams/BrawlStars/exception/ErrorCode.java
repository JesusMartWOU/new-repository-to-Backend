package com.devdreams.BrawlStars.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    NOT_FOUND(HttpStatus.NOT_FOUND);

    private final HttpStatus httpStatus;
    ErrorCode(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }
}
