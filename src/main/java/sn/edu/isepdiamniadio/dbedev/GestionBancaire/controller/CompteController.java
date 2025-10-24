package sn.edu.isepdiamniadio.dbedev.GestionBancaire.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Client;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Compte;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository.ClientRepository;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository.CompteRepository;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.service.BanqueService;


import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comptes")
public class CompteController {

    private final BanqueService service;
    private final CompteRepository compteRepo;
    private final ClientRepository clientRepo;

    @GetMapping("/clients")
    public List<Client> getClients() {
        return clientRepo.findAll();
    }

    @GetMapping("/solde")
    public ResponseEntity<Double> getSolde(@RequestParam Long idCompte) {
        double solde = service.consulterSolde(idCompte);
        return ResponseEntity.ok(solde);
    }

    @PostMapping("/create")
    public ResponseEntity<Compte> createCompte(@RequestBody Compte compte) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.creerCompte(compte));
    }

    @PostMapping("/transfere")
    public ResponseEntity<String> transfert(@RequestParam Long source,
                                            @RequestParam Long destination,
                                            @RequestParam double montant) {
        service.transfert(source, destination, montant);
        return ResponseEntity.ok("Transfert effectué avec succès !");
    }
}
