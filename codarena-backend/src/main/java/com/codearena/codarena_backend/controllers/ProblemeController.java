package com.codearena.codarena_backend.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codearena.codarena_backend.entites.Problemes;
import com.codearena.codarena_backend.services.ProblemeService;

@RestController 
@RequestMapping ("/api/problemes")
public class ProblemeController {

    private final ProblemeService problemeService;

    public ProblemeController(ProblemeService problemeService)
    {
        this.problemeService = problemeService;
    }
    
    @GetMapping
    public ResponseEntity<List<Problemes>> getAllUsers() {
        return ResponseEntity.ok(problemeService.getAllUsers());
    }
}
