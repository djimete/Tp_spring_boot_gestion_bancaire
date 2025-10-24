package sn.edu.isepdiamniadio.dbedev.GestionBancaire.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Client;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository.ClientRepository;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientRepository clientRepository;

    /**
     * GET /clients
     * Accessible par les rôles USER et ADMIN
     * → Affiche la liste de tous les clients.
     */
    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        List<Client> clients = clientRepository.findAll();
        return ResponseEntity.ok(clients);
    }

    /**
     * GET /clients/{id}
     * → Récupère un client spécifique par son ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client non trouvé"));
        return ResponseEntity.ok(client);
    }

    /**
     * POST /clients
     * Accessible uniquement par ADMIN
     * → Crée un nouveau client.
     */
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        if (client.getNom() == null || client.getEmail() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nom et email sont obligatoires");
        }
        Client savedClient = clientRepository.save(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClient);
    }

    /**
     * DELETE /clients/{id}
     * Accessible uniquement par ADMIN
     * → Supprime un client existant.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Client non trouvé");
        }
        clientRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
