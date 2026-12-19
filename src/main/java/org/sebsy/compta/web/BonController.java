package org.sebsy.compta.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.sebsy.compta.DTOs.BonDto;
import org.sebsy.compta.service.BonService;
import org.sebsy.compta.service.NouveauBon;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class BonController {

    private final BonService bonService;

    // get bon par nums
    @GetMapping("/api/bons/{numero}")
    public BonDto getBon(@PathVariable int numero) {
        return bonService.trouver(numero);
    }

    // post un boon
    @PostMapping("/api/bons")
    public ResponseEntity<BonDto> creerBon(@Valid @RequestBody NouveauBon nouveauBon) {
        BonDto creer = bonService.creer(nouveauBon);
        return ResponseEntity.created(URI.create("/api/bons/" + creer.numero())).body(creer);
    }

    // pagination des bons par founisseur id
    @GetMapping("/api/fournisseurs/{id}/bons")
    public Page<BonDto> getBons(@PathVariable Long id, @ParameterObject Pageable pageable) {
        return bonService.parFournisseur(id, pageable);
    }
}
