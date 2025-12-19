package com.main.practice.bootms01discoveryclientproducer.controllers;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wish-api")
public class WishController {

    @Value("${spring.application.instance-id}")
    private String instanceId;

    @GetMapping("/display")
    public ResponseEntity<String> wishMsg(){
        return ResponseEntity.ok("Good Morning......"+instanceId);
    }

}
