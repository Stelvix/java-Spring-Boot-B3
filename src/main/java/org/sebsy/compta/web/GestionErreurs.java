package org.sebsy.compta.web;

import org.sebsy.compta.service.Conflit;
import org.sebsy.compta.service.Introuvable;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GestionErreurs {
    // pour la gestion des erreurs 404
    @ExceptionHandler(Introuvable.class)
    public ProblemDetail introuvable(Introuvable introuvable) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, introuvable.getMessage());
    }

    // pour les conflicts 409
    @ExceptionHandler(Conflit.class)
    public ProblemDetail conflit(Conflit conflit) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, conflit.getMessage());
    }

    // pour lesdemandes invalides 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail invalide(MethodArgumentNotValidException e) {
        Map<String, String> champs = new LinkedHashMap<>();
        for (FieldError erreur : e.getBindingResult().getFieldErrors()) {
            champs.put(erreur.getField(), erreur.getDefaultMessage());
        }

        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "La demande est invalide");
        probleme.setProperty("champs", champs);
        return probleme;
    }

    // 400 : tri sur une propriété qui n'existe pas
    @ExceptionHandler(PropertyReferenceException.class)
    public ProblemDetail triInconnu(PropertyReferenceException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                "Tri impossible : la propriété " + e.getPropertyName() + " n'existe pas");
    }
}
