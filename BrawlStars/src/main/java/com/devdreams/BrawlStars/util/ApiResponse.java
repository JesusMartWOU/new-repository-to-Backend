package com.devdreams.BrawlStars.util;

import com.devdreams.BrawlStars.exception.ErrorCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import java.time.Instant;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private final boolean success;
    private final String message;
    private final T data;
    private final ErrorCode errorCode;
    private final Instant timestamp;

    public ApiResponse(boolean success, String message, T data, ErrorCode errorCode) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.errorCode = errorCode;
        this.timestamp = Instant.now();
    }

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "OK", data, null);
    }

    public static <T> ApiResponse<T> fail(String message, ErrorCode errorCode) {
        return new ApiResponse<>(false, message, null, errorCode);
    }
}
