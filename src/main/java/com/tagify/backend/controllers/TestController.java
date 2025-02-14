package com.tagify.backend.controllers;

import com.tagify.backend.dtos.ContentDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;


@RestController
public class TestController {

    @GetMapping("/helloWorld")
    public ResponseEntity<ContentDto> getGreeting() {
        return ResponseEntity.ok(new ContentDto("Hello mikal"));
    }

    @RequestMapping(value = "/testEndpoint", method = RequestMethod.GET)
    public void testRedirect(HttpServletResponse httpServletResponse) {
        httpServletResponse.setHeader("Location", "http://localhost:3000");
        httpServletResponse.setStatus(302);
    }

    @RequestMapping(value = "/redirect", method = RequestMethod.GET)
    public ModelAndView method() {
        return new ModelAndView("redirect:" + "http://localhost:3000/home");
    }
}
