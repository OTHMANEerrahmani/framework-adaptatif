package com.othmane.pfa.monitoring;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.othmane.pfa.Analyze.Anomalie;
import com.othmane.pfa.Analyze.AnomalyDetector;
import com.othmane.pfa.plan.Decision;
import com.othmane.pfa.plan.RuleEngine;
import com.othmane.pfa.knowledge.KnowledgeBase;
import com.othmane.pfa.Configuration;

public class MonitorService {
    private final List<MetricsCollector> collecteurs = new ArrayList<>();
    private ScheduledExecutorService scheduler;
    
    // Le detecteur d'anomalies
    private AnomalyDetector detecteur;

    public MonitorService(Configuration config) {
        this.detecteur = new AnomalyDetector(config);
    }
    
    // Le moteur de regles (Phase Plan)
    private RuleEngine moteurRegles = new RuleEngine();
    
    // A AJOUTER : La base de connaissances (Phase Knowledge)
    private KnowledgeBase knowledge = new KnowledgeBase();

    /**
     * Enregistre un collecteur de métriques.
     */
    public void enregistrerCollecteur(MetricsCollector collecteur) {
        collecteurs.add(collecteur);
        System.out.println("[MONITOR] Collecteur enregistre : " + collecteur.nom());
    }

    /**
     * Demarre le monitoring a intervalles reguliers.
     */
    public void demarrer(int intervalleSecondes) {
        scheduler = Executors.newScheduledThreadPool(2, r -> {
            Thread t = new Thread(r, "framework-monitor");
            t.setDaemon(true);
            return t;
        });

        // Tache 1 : collecte et analyse (existante)
        scheduler.scheduleAtFixedRate(
                this::collecterEtAfficher,
                0, intervalleSecondes, TimeUnit.SECONDS
        );

        // Tache 2 : affichage des stats toutes les 30 secondes (NOUVEAU)
        scheduler.scheduleAtFixedRate(
                this::afficherStatistiques,
                30, 30, TimeUnit.SECONDS
        );

        System.out.println("[MONITOR] Demarre - intervalle " + intervalleSecondes + "s");
    }

    /**
     * Executer le cycle complet de collecte et affichage.
     */
    private void collecterEtAfficher() {
        for (MetricsCollector collecteur : collecteurs) {
            List<Metric> metriques = collecteur.collecter();
            afficherMetriques(collecteur.nom(), metriques);

            // Phase Analyze
            List<Anomalie> anomalies = detecteur.analyser(metriques);
            
            // Phase Plan + memorisation
            for (Anomalie anomalie : anomalies) {
                knowledge.enregistrerAnomalie(anomalie); // NOUVEAU
                System.out.println("  -> " + anomalie.formatLog());
                
                Decision decision = moteurRegles.decider(anomalie);
                knowledge.enregistrerDecision(decision); // NOUVEAU
                System.out.println("     [DECISION] " + decision.description());
            }
        }
    }
    
    /**
     * Methode publique pour afficher les statistiques.
     * Appelable depuis l'exterieur ou periodiquement.
     */
    public void afficherStatistiques() {
        knowledge.afficherResume();
    }

    /**
     * Affichage console des métriques.
     */
    private void afficherMetriques(String source, List<Metric> metriques) {
        StringBuilder sb = new StringBuilder("[" + source + "] ");
        for (Metric m : metriques) {
            sb.append(m.nom()).append("=").append(String.format("%.0f", m.valeur())).append(m.unite()).append(" ");
        }
        System.out.println(sb.toString());
    }
}
