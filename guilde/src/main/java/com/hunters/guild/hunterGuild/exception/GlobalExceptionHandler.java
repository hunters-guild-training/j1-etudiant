package com.hunters.guild.hunterGuild.exception;

import com.hunters.guild.hunterGuild.exception.custom.HunterNotFound;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({EntityNotFoundException.class, HunterNotFound.class})
    public ResponseEntity<ProblemDetail> notFound(RuntimeException ex) {
        return reponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> mauvaiseRequete(IllegalArgumentException ex) {
        return reponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // Route ou verbe qui n'existe pas : 404 ou 405, pas une panne du serveur
    @ExceptionHandler({NoResourceFoundException.class, HttpRequestMethodNotSupportedException.class})
    public ResponseEntity<ProblemDetail> routeInconnue(Exception ex) {
        ErrorResponse erreur = (ErrorResponse) ex;
        return ResponseEntity.status(erreur.getStatusCode()).body(erreur.getBody());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> interne(Exception ex) {
        System.err.println("Erreur non gérée: " + ex);
        return reponse(HttpStatus.INTERNAL_SERVER_ERROR, "Une erreur interne est survenue");
    }

    private static ResponseEntity<ProblemDetail> reponse(HttpStatus statut, String detail) {
        return ResponseEntity.status(statut).body(ProblemDetail.forStatusAndDetail(statut, detail));
    }
}
