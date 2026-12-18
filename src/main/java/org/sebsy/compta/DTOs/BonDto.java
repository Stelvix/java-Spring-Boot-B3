package org.sebsy.compta.DTOs;

import org.sebsy.compta.domain.Bon;
import org.sebsy.compta.domain.Statut;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BonDto(int numero, LocalDateTime date, String fournisseur, Statut statut, List<LigneDto> lignes, BigDecimal totalHt) {
    public static BonDto of(Bon bon) {
        return new BonDto(
                bon.getNumero(),
                bon.getDateCommande(),
                bon.getFournisseur().getNom(),
                bon.getStatut(),
                bon.getLignes().stream().map(LigneDto::of).toList(),
                bon.getMontant()
        );
    }
}
