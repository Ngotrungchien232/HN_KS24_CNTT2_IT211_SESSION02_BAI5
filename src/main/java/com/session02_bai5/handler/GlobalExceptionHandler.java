package com.session02_bai5.handler;

import com.session02_bai5.dto.ErrorResponse;
import com.session02_bai5.exception.InvalidWishException;
import com.session02_bai5.exception.WishLimitExceededException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Hết lượt ước → 403
    @ExceptionHandler(WishLimitExceededException.class)
    public ResponseEntity<ErrorResponse> handleWishLimit(WishLimitExceededException ex) {
        return new ResponseEntity<>(
                new ErrorResponse(ex.getMessage(), 403),
                HttpStatus.FORBIDDEN
        );
    }

    // Điều ước không hợp lệ → 403
    @ExceptionHandler(InvalidWishException.class)
    public ResponseEntity<ErrorResponse> handleInvalidWish(InvalidWishException ex) {
        return new ResponseEntity<>(
                new ErrorResponse(ex.getMessage(), 403),
                HttpStatus.FORBIDDEN
        );
    }

    // Dữ liệu thiếu/sai → 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex) {
        return new ResponseEntity<>(
                new ErrorResponse(ex.getMessage(), 400),
                HttpStatus.BAD_REQUEST
        );
    }
}