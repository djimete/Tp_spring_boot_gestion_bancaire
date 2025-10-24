package sn.edu.isepdiamniadio.dbedev.GestionBancaire.service;

import org.springframework.stereotype.Service;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Client;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository.ClientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // Récupérer tous les clients
    public List<Client> lesClients() {
        return clientRepository.findAll();
    }

    // Récupérer un client par ID
    public Client clientParId(Long id) {
        Optional<Client> client = clientRepository.findById(id);
        return client.orElse(null);
    }

    // Ajouter un client
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    // Supprimer un client
    public void supprimerClient(Long id) {
        clientRepository.deleteById(id);
    }
}
