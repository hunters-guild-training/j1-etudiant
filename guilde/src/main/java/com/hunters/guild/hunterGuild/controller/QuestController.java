package com.hunters.guild.hunterGuild.controller;

import com.hunters.guild.hunterGuild.domain.dto.Quest;
import com.hunters.guild.hunterGuild.service.QuestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quests")
public class QuestController {

    private final QuestService questService;

    public QuestController(QuestService questService) {
        this.questService = questService;
    }

    @GetMapping("/{id}")
    public Quest getQuest(@PathVariable Long id) {
        return questService.getQuest(id);
    }

    @PatchMapping("/{id}/complete")
    public void completeQuest(@PathVariable Long id) {
        questService.completeQuest(id);
    }
}
