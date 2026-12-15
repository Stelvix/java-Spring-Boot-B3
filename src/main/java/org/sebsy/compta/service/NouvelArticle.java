package org.sebsy.compta.service;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// j'écris mon record pour le nouvel article
    public record NouvelArticle(

            @NotBlank
            @Size(max = 13)
            String ref,

            @NotBlank
            String designation,

            @NotNull
            @DecimalMin(value = "0.0")
            BigDecimal prix,

            @NotNull
            Long fournisseurId
    ) { }

