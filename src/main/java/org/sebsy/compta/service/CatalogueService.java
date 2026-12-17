package org.sebsy.compta.service;

import org.sebsy.compta.DTOs.ArticleDto;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.repo.ArticleRepository;
import org.sebsy.compta.repo.FournisseurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional(readOnly = true)
public class CatalogueService {

    private final ArticleRepository articleRepository;
    private final FournisseurRepository fournisseurRepository;

    public CatalogueService(ArticleRepository articleRepository, FournisseurRepository fournisseurRepository) {
        this.articleRepository = articleRepository;
        this.fournisseurRepository = fournisseurRepository;
    }


    // Méthode pour get tout les articles.
     public List<ArticleDto> tous(){
        return articleRepository
                .findAllByOrderByRef()
                .stream()
                .map(ArticleDto::of)
                .toList();
    }

    // Méthode pour get les articles par fournisseur ID
     public List<ArticleDto> parFournisseur(Long id){

        boolean existingFournisseur =  fournisseurRepository.existsById(id);
        if (!existingFournisseur) {
            throw new Introuvable("Fournisseur" + " " + id + " " +"introuvable");
        }
        return articleRepository
                .findByFournisseurIdOrderByPrix(id)
                .stream()
                .map(ArticleDto::of)
                .toList();
    };

    // trouver un article par id
    public ArticleDto trouver(Long id){
       return articleRepository
               .findById(id)
               .map(ArticleDto::of)
               .orElseThrow(() ->new Introuvable("l'article avec l'id " + id + " n'a pas été trouvé."));
    }



}
