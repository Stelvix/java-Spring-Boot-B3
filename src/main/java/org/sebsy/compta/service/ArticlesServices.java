package org.sebsy.compta.service;

import org.sebsy.compta.DTOs.ArticleDto;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.repo.ArticleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class ArticlesServices {
    private ArticleRepository articleRepository;

    public ArticlesServices(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public ArticleDto findArticlesByRef(String ref) {
        Article article = articleRepository.findByRef(ref)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Article non trouvé"));

        return ArticleDto.of(article);
    }
}
