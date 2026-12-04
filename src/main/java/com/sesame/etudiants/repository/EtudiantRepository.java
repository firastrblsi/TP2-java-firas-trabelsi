package com.sesame.etudiants.repository;

import com.sesame.etudiants.model.Etudiant;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EtudiantRepository {

    private final List<Etudiant> etudiants = new ArrayList<>();
    private Long prochainId = 4L;

    public EtudiantRepository() {
        etudiants.add(new Etudiant(1L, "Amine", "amine@sesame.tn", "Informatique"));
        etudiants.add(new Etudiant(2L, "Sarah", "sarah@sesame.tn", "Informatique"));
        etudiants.add(new Etudiant(3L, "Youssef", "youssef@sesame.tn", "Gestion"));
    }

    public List<Etudiant> findAll() {
        return etudiants;
    }

    public Etudiant findById(Long id) {
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getId().equals(id)) {
                return etudiant;
            }
        }
        return null;
    }

    public List<Etudiant> findByFiliere(String filiere) {
        List<Etudiant> resultats = new ArrayList<>();
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getFiliere() != null
                    && etudiant.getFiliere().equalsIgnoreCase(filiere)) {
                resultats.add(etudiant);
            }
        }
        return resultats;
    }

    public Etudiant save(Etudiant etudiant) {
        etudiant.setId(prochainId);
        prochainId++;
        etudiants.add(etudiant);
        return etudiant;
    }

    public boolean deleteById(Long id) {
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getId().equals(id)) {
                etudiants.remove(etudiant);
                return true;
            }
        }
        return false;
    }
}
