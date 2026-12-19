package org.sebsy.compta.repo;

import org.sebsy.compta.domain.Bon;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BonRepository extends JpaRepository<Bon, Long> {
    // chercher un bon par son numero
    Optional<Bon> findByNumero(int numero);

    Optional<Bon> findFirstByOrderByNumeroDesc();

    Page<Bon> findByFournisseurId(Long fournisseurId, Pageable pageable);
}
