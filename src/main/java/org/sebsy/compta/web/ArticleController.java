package org.sebsy.compta.web;

import lombok.RequiredArgsConstructor;
import org.sebsy.compta.DTOs.ArticleDto;
import org.sebsy.compta.service.CatalogueService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor

public class ArticleController {

    private final CatalogueService catalogueService;

    // get les articles par fournisseur id
    @GetMapping("/api/fournisseurs/{id}/articles")
    public List<ArticleDto> getArticles(@PathVariable Long id) {
        return catalogueService.parFournisseur(id);
    }

}
