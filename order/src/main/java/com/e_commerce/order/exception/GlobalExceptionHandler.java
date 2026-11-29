package com.e_commerce.order.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex,HttpServletRequest r){return body(HttpStatus.NOT_FOUND,ex.getMessage(),r);}
    @ExceptionHandler(feign.FeignException.class)
    public ResponseEntity<Map<String,Object>> feign(feign.FeignException ex,HttpServletRequest r){return body(HttpStatus.BAD_GATEWAY,"A dependent service is unavailable",r);}
    private ResponseEntity<Map<String,Object>> body(HttpStatus s,String m,HttpServletRequest r){Map<String,Object>b=new HashMap<>();b.put("timestamp",Instant.now());b.put("status",s.value());b.put("error",s.getReasonPhrase());b.put("message",m);b.put("path",r.getRequestURI());return ResponseEntity.status(s).body(b);}
}
