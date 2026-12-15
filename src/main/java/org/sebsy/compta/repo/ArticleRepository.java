package org.sebsy.compta.repo;

import org.sebsy.compta.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByFournisseurIdOrderByPrix(Long fournisseurId);

    // Récupérer un article par sa référence
    Optional<Article> findByRef(String ref);

    // vérifier l'existence d'une référence
    boolean existsByRef(String ref);

    // récupérer tout les articles triés par ref
    List<Article> findAllByOrderByRef();
}
