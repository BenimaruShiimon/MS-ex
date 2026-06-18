package com.example.configclient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ClientController {

    @Value("${active.profiles}")
    private String returnMessageFronProfilesConfig;

    @GetMapping
    public String getProfile() {
        return returnMessageFronProfilesConfig;
    }
}
