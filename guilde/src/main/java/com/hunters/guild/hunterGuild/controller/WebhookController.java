package com.hunters.guild.hunterGuild.controller;

import com.hunters.guild.hunterGuild.service.QuestService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Le Trésor rappellera ici quand un paiement sera fait. */
@RestController
@RequestMapping("/api/webhooks")
public class WebhookController {

    public record AvisPaiement(long quete, int montant) {}

    private final QuestService questService;

    public WebhookController(QuestService questService) {
        this.questService = questService;
    }

    // A VOUS (bloc 10) : un point d'entrée qui reçoit l'avis, et marque la quête payée.
    // Le service dispose de markPaid(id).
}
