package com.codearena.codarena_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codearena.codarena_backend.entites.Problemes;

public interface ProblemesRepository extends  JpaRepository<Problemes, Long> {
    Optional<Problemes> findByTitle(String title);
}
