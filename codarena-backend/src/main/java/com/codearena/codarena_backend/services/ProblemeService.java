package com.codearena.codarena_backend.services;


import java.util.List;

import org.springframework.stereotype.Service;

import com.codearena.codarena_backend.entites.Problemes;
import com.codearena.codarena_backend.repository.ProblemesRepository;

@Service 
public class ProblemeService {
    private final  ProblemesRepository  problemesRepository;

    public ProblemeService(ProblemesRepository problemesRepository)
    {
        this.problemesRepository = problemesRepository;
    }

      public Problemes createUser(Problemes problemes) {
        return  problemesRepository.save(problemes); // Inserts if ID is null, updates if ID exists
    }

    public List<Problemes> getAllUsers() {
        return problemesRepository.findAll();
    }
}
