package com.am.ecommerceproducts;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {

 @RequestMapping("/error")
 public String handleError(HttpServletRequest request, Model model) {
  Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
  Object exception = request.getAttribute("jakarta.servlet.error.exception");
  Object path = request.getAttribute("jakarta.servlet.error.request_uri");

  model.addAttribute("path", path);
  System.out.println("handleError " + status);
  if (status != null) {
   Integer statusCode = Integer.valueOf(status.toString());

   if(statusCode == HttpStatus.NOT_FOUND.value()) {
    return "error-404";
   }
   else if(statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) {
    return "error-500";
   }
  }
  return "error";
 }
}