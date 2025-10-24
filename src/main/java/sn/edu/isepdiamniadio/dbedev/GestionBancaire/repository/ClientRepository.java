package sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Client;
public interface ClientRepository extends JpaRepository<Client, Long> {
}
