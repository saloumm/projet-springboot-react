package com.tonprojet.gestionetudiants.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "etudiants")
public class Etudiant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, message = "Le nom doit avoir au moins 2 caractères")
    @Column(nullable = false)
    private String nom;
    
    @NotNull(message = "L'âge est obligatoire")
    @Min(value = 20, message = "L'étudiant doit avoir au moins 20 ans")
    @Column(nullable = false)
    private Integer age;
    
    @NotBlank(message = "Le cours est obligatoire")
    @Column(nullable = false)
    private String cours;
    
    public Etudiant() {}
    
    public Etudiant(String nom, Integer age, String cours) {
        this.nom = nom;
        this.age = age;
        this.cours = cours;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    
    public String getCours() { return cours; }
    public void setCours(String cours) { this.cours = cours; }
}