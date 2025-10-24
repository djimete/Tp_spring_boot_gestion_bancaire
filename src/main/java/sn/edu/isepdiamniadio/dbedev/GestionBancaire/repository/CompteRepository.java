package sn.edu.isepdiamniadio.dbedev.GestionBancaire.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepdiamniadio.dbedev.GestionBancaire.models.Compte;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
