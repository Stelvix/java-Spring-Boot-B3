package org.sebsy.compta.controllers;

import org.sebsy.compta.DTOs.ArticleDto;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.service.FournisseurServices;
import org.sebsy.compta.service.Introuvable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/")
public class ArticleController {
    private final FournisseurServices fournisseurServices;

    // controller
    public ArticleController(FournisseurServices fournisseurServices) {
        this.fournisseurServices = fournisseurServices;
    }

    // méthode qui permet de passer en params un fournisseur ID
    @GetMapping("/{fournisseurID}")
    public List<ArticleDto> getArticlesByFournisseurID(@PathVariable long fournisseurID) {
        List<ArticleDto> articles = fournisseurServices.findbyFourniseurIdOrdereByPrix(fournisseurID);
        if (articles.isEmpty()) {
            throw new Introuvable("Aucun article pour le fournisseur " + fournisseurID);
        }
        return articles;
    }
    /*
    // Get l'article par ref
    @GetMapping("/{ref}")
    public List<ArticleDto> getArticlesByRef(@PathVariable String ref) {
    publ
    }*/
}
