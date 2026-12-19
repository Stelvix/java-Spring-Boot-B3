package org.sebsy.compta.service;

import org.sebsy.compta.DTOs.BonDto;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.domain.Bon;
import org.sebsy.compta.domain.Fournisseur;
import org.sebsy.compta.repo.ArticleRepository;
import org.sebsy.compta.repo.BonRepository;
import org.sebsy.compta.repo.FournisseurRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
public class BonService {
    private BonRepository bonRepository;
    private FournisseurRepository fournisseurRepository;
    private ArticleRepository articleRepository;
    public BonService(BonRepository bonRepository,  FournisseurRepository fournisseurRepository, ArticleRepository articleRepository) {
        this.bonRepository = bonRepository;
        this.fournisseurRepository = fournisseurRepository;
        this.articleRepository = articleRepository;
    }

    // trouver un bon par numéro
    public BonDto trouver(int numero){
        return bonRepository.findByNumero(numero)
                .map(BonDto::of)
                .orElseThrow(()-> new Introuvable("Le bon de commande avec le numéro " + " n' pas été trouve"));
    }

    // creer un bon
    @Transactional
    public BonDto creer(NouveauBon nouveauBon){
// chercher le fournisser
        Fournisseur existonFournisseur =
                fournisseurRepository
                        .findById(nouveauBon.fournisseurId())
                        .orElseThrow(()-> new Introuvable("Le fournisseur n'existe pas"));

        int numero = bonRepository
                .findFirstByOrderByNumeroDesc()
                .map(b -> b.getNumero() + 1)
                .orElse(1);

        Bon newBon = new Bon(numero, LocalDateTime.now(), existonFournisseur);

        for(NouvelleLigne ligne : nouveauBon.lignes()){
            Article article = articleRepository
                    .findById(ligne.articleId())
                    .orElseThrow(() -> new Introuvable("Le article " + ligne.articleId() +" n'existe pas"));

            if (!article.getFournisseur().getId().equals(existonFournisseur.getId())) {
                throw new Conflit("L'article " + article.getRef() + " est vendu par un autre fournisseur");
            }
            try {
                newBon.ajouterLigne(article, ligne.quantite());
            } catch (IllegalStateException e) {
                throw new Conflit("L'article " + article.getRef() + " est présent sur deux lignes");
            }
        }

        return BonDto.of(bonRepository.save(newBon));


    }

    // les bons d'un fournisseur, page par page
    public Page<BonDto> parFournisseur(Long fournisseurId, Pageable pageable) {
        if (!fournisseurRepository.existsById(fournisseurId)) {
            throw new Introuvable("Fournisseur " + fournisseurId + " introuvable");
        }
        return bonRepository.findByFournisseurId(fournisseurId, pageable).map(BonDto::of);
    }

}
