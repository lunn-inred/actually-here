package com.actuallyhere.api.services;

import org.springframework.stereotype.Service;

@Service
public class PlaceholderService {
    public String getStatus() {
        return "Service active";
    }
}
