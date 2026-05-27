package com.example.java_service_ss12_b4.exception;

import com.example.java_service_ss12_b4.exception.StudentNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, Object>>
    handleStudentNotFound(StudentNotFoundException ex) {

        logger.warn(ex.getMessage());

        Map<String, Object> response = new HashMap<>();

        response.put("error", ex.getMessage());
        response.put("status", 404);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>>
    handleGeneralException(Exception ex) {

        logger.error("Unexpected error: {}", ex.getMessage());

        Map<String, Object> response = new HashMap<>();

        response.put("error", "Internal Server Error");
        response.put("status", 500);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}