package org.sebsy.compta.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.sebsy.compta.DTOs.ArticleDto;
import org.sebsy.compta.service.CatalogueService;
import org.sebsy.compta.service.NouvelArticle;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
@RestController
@RequiredArgsConstructor

public class ArticleController {

    private final CatalogueService catalogueService;

    // get les articles par fournisseur id
    @GetMapping("/api/fournisseurs/{id}/articles")
    public List<ArticleDto> getArticlesParFournisseurId(@PathVariable Long id) {
        return catalogueService.parFournisseur(id);
    }

    // Get article par id
    @GetMapping("/api/articles/{id}")
    public ArticleDto getArticleParId(@PathVariable Long id) {
        return catalogueService.trouver(id);
    }

    // Get tout les articles avec pagination
    @GetMapping("/api/articles")
    public Page<ArticleDto> getArticlesPageable(@ParameterObject Pageable pageable) {
        return catalogueService.page(pageable);
    }

    // post pour creer un article avec son fournisseur.
    @PostMapping("/api/articles")
    public ResponseEntity<ArticleDto> createArticle(@Valid @RequestBody NouvelArticle nouvelArticle) {
        ArticleDto cree = catalogueService.creer(nouvelArticle);
        URI location = URI.create("/api/articles/" + cree.id());
        return ResponseEntity.created(location).body(cree);
    }

}
