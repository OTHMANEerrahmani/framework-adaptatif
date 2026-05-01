package com.othmane.pfa.knowledge;

import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Collectors;

import com.othmane.pfa.Analyze.Anomalie;
import com.othmane.pfa.Analyze.GraviteAnomalie;
import com.othmane.pfa.Analyze.TypeAnomalie;
import com.othmane.pfa.plan.Decision;

/**
 * Composant Knowledge de la boucle MAPE-K.
 * Historise les anomalies detectees et les decisions prises.
 */
public class KnowledgeBase {

    private static final int TAILLE_MAX_HISTORIQUE = 1000;

    private final ConcurrentLinkedQueue<Anomalie> historiqueAnomalies = new ConcurrentLinkedQueue<>();
    private final ConcurrentLinkedQueue<Decision> historiqueDecisions = new ConcurrentLinkedQueue<>();

    /**
     * Enregistre une anomalie dans l'historique.
     */
    public void enregistrerAnomalie(Anomalie anomalie) {
        historiqueAnomalies.add(anomalie);
        while (historiqueAnomalies.size() > TAILLE_MAX_HISTORIQUE) {
            historiqueAnomalies.poll(); // retire le plus ancien
        }
    }

    /**
     * Enregistre une decision dans l'historique.
     */
    public void enregistrerDecision(Decision decision) {
        historiqueDecisions.add(decision);
        while (historiqueDecisions.size() > TAILLE_MAX_HISTORIQUE) {
            historiqueDecisions.poll();
        }
    }

    public int nombreAnomalies() {
        return historiqueAnomalies.size();
    }

    /**
     * Retourne le nombre d'anomalies par type.
     */
    public Map<TypeAnomalie, Long> compterParType() {
        return historiqueAnomalies.stream()
                .collect(Collectors.groupingBy(
                        Anomalie::type,
                        Collectors.counting()
                ));
    }

    /**
     * Retourne le nombre d'anomalies par gravite.
     */
    public Map<GraviteAnomalie, Long> compterParGravite() {
        return historiqueAnomalies.stream()
                .collect(Collectors.groupingBy(
                        Anomalie::gravite,
                        Collectors.counting()
                ));
    }

    /**
     * Affiche un resume de la base de connaissance.
     */
    public void afficherResume() {
        System.out.println("=== RESUME KNOWLEDGE ===");
        System.out.println("Total anomalies : " + nombreAnomalies());
        System.out.println("Total decisions : " + historiqueDecisions.size());
        System.out.println("Par type : " + compterParType());
        System.out.println("Par gravite : " + compterParGravite());
        System.out.println("========================");
    }
}
