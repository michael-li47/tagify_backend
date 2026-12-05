package com.tagify.backend.controllers;

import com.tagify.backend.dtos.ContentDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TestController {

    @GetMapping("/helloWorld")
    public ResponseEntity<ContentDto> getGreeting() {
        return ResponseEntity.ok(new ContentDto("Hello mikal"));
    }
}
