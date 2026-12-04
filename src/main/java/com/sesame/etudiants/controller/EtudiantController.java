package com.sesame.etudiants.controller;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.service.EtudiantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> lister(
            @RequestParam(required = false) String filiere) {
        if (filiere == null) {
            return ResponseEntity.ok(service.lister());
        }
        return ResponseEntity.ok(service.rechercherParFiliere(filiere));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> trouver(@PathVariable Long id) {
        Etudiant etudiant = service.trouver(id);
        if (etudiant == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(etudiant);
    }

    @PostMapping
    public ResponseEntity<Etudiant> creer(@RequestBody Etudiant etudiant) {
        try {
            Etudiant sauvegarde = service.creer(etudiant);
            return ResponseEntity.status(HttpStatus.CREATED).body(sauvegarde);
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (service.supprimer(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
