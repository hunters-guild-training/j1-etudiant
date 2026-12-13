package com.hunters.guild.hunterGuild.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** Le client du Trésor royal. */
@Component
public class TresorClient {

    private final RestClient tresor;

    public TresorClient(@Value("${tresor.url}") String url) {
        this.tresor = RestClient.create(url);
    }


    // avec l'adresse de votre point d'entrée (la base est dans la propriété guilde.url).
    public void payer(long queteId, int montant) {
        String corps = "{\"quete\":" + queteId + ",\"montant\":" + montant + "}";
        tresor.post().uri("/paiements")
                .contentType(MediaType.APPLICATION_JSON)
                .body(corps)
                .retrieve()
                .toBodilessEntity();
    }
}
