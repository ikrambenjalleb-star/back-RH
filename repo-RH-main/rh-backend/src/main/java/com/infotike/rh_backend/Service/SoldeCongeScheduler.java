package com.infotike.rh_backend.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SoldeCongeScheduler {

    private final CongeService congeService;

    // ── Chaque jour à 00:01 — vérifie si c'est l'anniversaire mensuel ──
    @Scheduled(cron = "0 1 0 * * *")
    public void ajouterDeuxJoursParMois() {
        congeService.crediterTousLesEmployes();
    }

    // ── Au démarrage du serveur — initialise tous les soldes ──
    @Scheduled(initialDelay = 5000, fixedDelay = Long.MAX_VALUE)
    public void initialiserSoldesAuDemarrage() {
        System.out.println("🚀 Initialisation automatique des soldes au démarrage...");
        congeService.initialiserTousLesSoldes();
    }
}