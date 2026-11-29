package com.e_commerce.auth.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.Instant; import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Map<String,Object>> invalid(InvalidCredentialsException ex,HttpServletRequest r){return body(HttpStatus.UNAUTHORIZED,ex.getMessage(),r);}
    private ResponseEntity<Map<String,Object>> body(HttpStatus s,String m,HttpServletRequest r){Map<String,Object>b=new HashMap<>();b.put("timestamp",Instant.now());b.put("status",s.value());b.put("error",s.getReasonPhrase());b.put("message",m);b.put("path",r.getRequestURI());return ResponseEntity.status(s).body(b);}
}
