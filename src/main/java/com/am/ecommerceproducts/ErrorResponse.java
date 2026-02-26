package com.am.ecommerceproducts;

import lombok.Data;

@Data
class ErrorResponse {
 private String errorCode;
 private String message;

 /**
  * Constructor for creating an error response.
  *
  * @param error   the error title
  * @param message the error message
  */
 public ErrorResponse(String error, String message) {
  this.errorCode = error;
  this.message = message;
 }
}