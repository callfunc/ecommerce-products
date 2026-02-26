package com.am.ecommerceproducts;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ProductNotFoundException.class)
 public ResponseEntity<ErrorResponse> handle(ProductNotFoundException pnfe) {
  ErrorResponse err = new ErrorResponse("404", pnfe.getMessage());
  return new ResponseEntity<ErrorResponse>(err, HttpStatus.NOT_FOUND);
 }

 @ExceptionHandler(InvalidProductException.class)
 public ResponseEntity<ErrorResponse> handle(InvalidProductException ipe) {
  ErrorResponse err = new ErrorResponse("400", ipe.getMessage());
  return new ResponseEntity<ErrorResponse>(err, HttpStatus.BAD_REQUEST);
 }
}
