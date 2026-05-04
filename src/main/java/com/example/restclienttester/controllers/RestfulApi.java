package com.example.restclienttester.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restclienttester.exception.ObjectNotFoundException;
import com.example.restclienttester.model.ApiObject;
import com.example.restclienttester.service.RestfulApiService;

@RestController
@RequestMapping("/restfulapi")
public class RestfulApi {

  private final RestfulApiService restfulApiService;

  public RestfulApi(RestfulApiService restfulApiService) {
    this.restfulApiService = restfulApiService;
  }

  @GetMapping("/objects")
  public List<ApiObject> getObjects() {
    return restfulApiService.getObjects();
  }

  @GetMapping("/objects/{id}")
  public ApiObject getObjectById(@PathVariable Integer id) {
    ApiObject object = restfulApiService.getObjectById(id);
    if (object == null) {
      throw new ObjectNotFoundException(id);
    }
    return object;
  }
}
