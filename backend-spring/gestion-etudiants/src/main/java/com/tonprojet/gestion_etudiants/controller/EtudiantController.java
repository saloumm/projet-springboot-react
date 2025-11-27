package com.tonprojet.gestionetudiants.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import com.tonprojet.gestionetudiants.entity.Etudiant;
import com.tonprojet.gestionetudiants.repository.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "http://localhost:3000") 
public class EtudiantController {

    @Autowired
    private EtudiantRepository repository;

    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getEtudiantById(@PathVariable Long id) {
        Optional<Etudiant> etudiant = repository.findById(id);
        return etudiant.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createEtudiant(@Valid @RequestBody Etudiant etudiant) {
        Etudiant saved = repository.save(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEtudiant(@PathVariable Long id, @Valid @RequestBody Etudiant etudiantDetails) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        etudiantDetails.setId(id);
        Etudiant updated = repository.save(etudiantDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}