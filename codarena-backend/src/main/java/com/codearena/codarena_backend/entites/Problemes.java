package com.codearena.codarena_backend.entites;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity 
@Table(name="problems")
@Getter
@Setter 
public class Problemes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(name = "title", nullable = false, unique = true, length = 200)
    private String  title;

    @Column(name="description" , nullable=false,unique=false,length=200)
    private String description;

     @Column(name = "created_at", insertable = false, updatable = false) 
     private LocalDateTime createdAt;
}
