package com.project.messenger.controller;

import com.project.messenger.entity.AuthLog;
import com.project.messenger.service.ApiService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class ApiController {

    private final ApiService apiService;

    @GetMapping("/log")
    public ResponseEntity<List<AuthLog>> getAuthLogInfo(){
        return new ResponseEntity<>(apiService.getAuthLogInfo(), HttpStatus.OK);
    }

    @GetMapping("/log/{id}")
    public ResponseEntity<AuthLog> getAuthLogInfoById(@PathVariable Integer id){
        return new ResponseEntity<>(apiService.getAuthLogInfoById(id),HttpStatus.OK);
    }
}
