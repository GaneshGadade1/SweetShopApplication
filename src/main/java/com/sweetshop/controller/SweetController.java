package com.sweetshop.controller;

import com.sweetshop.model.Sweet;
import com.sweetshop.service.SweetService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sweets")
public class SweetController 
{

    private final SweetService sweetService;

    public SweetController(SweetService sweetService) 
    {
        this.sweetService = sweetService;
    }

    @PostMapping
    public ResponseEntity<Sweet> addSweet(@RequestBody Sweet sweet) 
    {
        Sweet saved = sweetService.addSweet(sweet);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Sweet>> getAllSweets() 
    {
        return ResponseEntity.ok(sweetService.getAllSweets());
    }
}
