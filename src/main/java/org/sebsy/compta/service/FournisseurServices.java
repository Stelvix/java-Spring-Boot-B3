package org.sebsy.compta.service;

import org.sebsy.compta.DTOs.ArticleDto;
import org.sebsy.compta.repo.ArticleRepository;
import org.sebsy.compta.repo.FournisseurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FournisseurServices {
    private FournisseurRepository fournisseurRepository;
    private ArticleRepository articleRepository;

    public FournisseurServices( FournisseurRepository fournisseurRepository, ArticleRepository articleRepository ) {
        this.fournisseurRepository = fournisseurRepository;
        this.articleRepository = articleRepository;
    }

    // récupérer les articles par FournisseurID et triées par prix
    public List<ArticleDto> findbyFourniseurIdOrdereByPrix(long fournisseurID) {
        return articleRepository.findByFournisseurIdOrderByPrix(fournisseurID)
                .stream()
                .map(ArticleDto::of)
                .toList();
    }
}
