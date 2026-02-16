package com.example.UserService.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SQLException.class)
    public ResponseEntity<Map<String,Object>> handleSqlException(SQLException ex){
        Map<String,Object> map=new HashMap<>();
        map.put("Message",ex.getMessage());
        map.put("code","400");
        map.put("timeStamp", Instant.now());
        return ResponseEntity.ok(map);
    }
}
