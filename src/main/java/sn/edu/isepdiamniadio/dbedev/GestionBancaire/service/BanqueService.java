package sn.edu.isepdiamniadio.dbedev.GestionBancaire.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Compte;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository.CompteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BanqueService {

    private final CompteRepository compteRepo;

    public Compte creerCompte(Compte compte) {
        return compteRepo.save(compte);
    }

    public double consulterSolde(Long idCompte) {
        return compteRepo.findById(idCompte)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte non trouvé"))
                .getSolde();
    }

    @Transactional
    public void transfert(Long idSource, Long idDest, double montant) {
        Compte c1 = compteRepo.findById(idSource)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte source introuvable"));
        Compte c2 = compteRepo.findById(idDest)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte destination introuvable"));

        if (c1.getSolde() < montant) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant");
        }

        c1.setSolde(c1.getSolde() - montant);
        c2.setSolde(c2.getSolde() + montant);
        compteRepo.saveAll(List.of(c1, c2));
    }
}
