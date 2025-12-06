package com.diar.project.my_app.util;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseHandler {

  public static ResponseEntity<Object> generateResponse(
      HttpStatus httpStatus,
      String status,
      String message,
      Object data) {

    Map<String, Object> map = new HashMap<>();
    map.put("status", status);
    map.put("message", message);

    if (data != null) {
      map.put("data", data);
    }

    return new ResponseEntity<>(map, httpStatus);
  }
}