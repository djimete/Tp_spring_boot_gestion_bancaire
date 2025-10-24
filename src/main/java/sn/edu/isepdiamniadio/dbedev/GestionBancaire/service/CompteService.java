package sn.edu.isepdiamniadio.dbedev.GestionBancaire.service;

import org.springframework.stereotype.Service;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Compte;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository.CompteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CompteService {

    private final CompteRepository compteRepository;

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    // Retourne la liste de tous les comptes
    public List<Compte> lesComptes() {
        return compteRepository.findAll();
    }

    //  Retourne un compte par son ID
    public Compte compteParId(Long id) {
        Optional<Compte> compte = compteRepository.findById(id);
        return compte.orElse(null);
    }

    // Ajoute un nouveau compte
    public Compte ajouterCompte(Compte compte) {
        return compteRepository.save(compte);
    }

    //  Supprime un compte par ID
    public void supprimerCompte(Long id) {
        compteRepository.deleteById(id);
    }
}
