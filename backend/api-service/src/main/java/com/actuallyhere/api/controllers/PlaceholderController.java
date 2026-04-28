package com.actuallyhere.api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlaceholderController {

    @GetMapping("/api/status")
    public String status() {
        return "API service running";
    }
}
