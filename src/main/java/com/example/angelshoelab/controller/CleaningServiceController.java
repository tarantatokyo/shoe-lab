package com.example.angelshoelab.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/pos/api")
@RestController
public class CleaningServiceController {

    @GetMapping("/cleaning-service")
    public ResponseEntity<String> cleaningService() {
        return ResponseEntity.ok("this is a test");
    }
}
