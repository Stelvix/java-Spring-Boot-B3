package org.sebsy.compta.DTOs;

import org.sebsy.compta.domain.Ligne;

import java.math.BigDecimal;

public record LigneDto(String ref, String designation, int quantite, BigDecimal montant) {
    public static LigneDto of(Ligne ligne) {
        return new LigneDto(ligne.getArticle().getRef(),
                ligne.getArticle().getDesignation(),
                ligne.getQuantite(),
                ligne.getMontant());
    }
}
