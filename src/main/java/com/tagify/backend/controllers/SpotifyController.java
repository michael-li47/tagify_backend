package com.tagify.backend.controllers;

import com.google.gson.JsonObject;
import com.tagify.backend.dtos.ContentDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpotifyController {

    @GetMapping(consumes = "/auth/getToken", produces = "application/json")
    public ResponseEntity<String> getToken(HttpServletRequest req) {
        String code = req.getHeader("code");

        String url = "https://accounts.spotify.com/api/token";
        


        return ResponseEntity.ok("Yippee");
    }

}
