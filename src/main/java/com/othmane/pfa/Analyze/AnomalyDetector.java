package com.othmane.pfa.Analyze;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.othmane.pfa.monitoring.Metric;
import com.othmane.pfa.Configuration;

/**
 * Phase Analyze de la boucle MAPE-K.
 * Analyse les metriques collectees et detecte les anomalies.
 */
public class AnomalyDetector {

    private final Configuration config;

    public AnomalyDetector(Configuration config) {
        this.config = config;
    }

    /**
     * Analyse une liste de metriques et retourne les anomalies detectees.
     */
    public List<Anomalie> analyser(List<Metric> metriques) {
        List<Anomalie> anomalies = new ArrayList<>();

        verifierMemoire(metriques).ifPresent(anomalies::add);
        verifierGc(metriques).ifPresent(anomalies::add);
        verifierThreads(metriques).ifPresent(anomalies::add);

        return anomalies;
    }

    private Optional<Anomalie> verifierMemoire(List<Metric> metriques) {
        double utilise = chercherValeur(metriques, "heap.utilise");
        double max = chercherValeur(metriques, "heap.max");

        if (max == 0) return Optional.empty();

        double pourcentage = (utilise / max) * 100;

        if (pourcentage >= config.getSeuilHeapCritique()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.SATURATION_MEMOIRE,
                    GraviteAnomalie.CRITICAL,
                    String.format("Heap a %.1f%% de la capacite", pourcentage),
                    pourcentage,
                    config.getSeuilHeapCritique()
            ));
        }

        if (pourcentage >= config.getSeuilHeapErreur()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.SATURATION_MEMOIRE,
                    GraviteAnomalie.ERROR,
                    String.format("Heap a %.1f%% de la capacite", pourcentage),
                    pourcentage,
                    config.getSeuilHeapErreur()
            ));
        }

        if (pourcentage >= config.getSeuilHeapWarning()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.SATURATION_MEMOIRE,
                    GraviteAnomalie.WARNING,
                    String.format("Heap a %.1f%% de la capacite", pourcentage),
                    pourcentage,
                    config.getSeuilHeapWarning()
            ));
        }

        return Optional.empty();
    }

    private Optional<Anomalie> verifierGc(List<Metric> metriques) {
        double gcTime = chercherValeur(metriques, "gc.time");

        if (gcTime >= config.getSeuilGcErreur()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.PRESSION_GC,
                    GraviteAnomalie.ERROR,
                    String.format("GC tres actif : %.0f ms cumules", gcTime),
                    gcTime,
                    config.getSeuilGcErreur()
            ));
        }

        if (gcTime >= config.getSeuilGcWarning()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.PRESSION_GC,
                    GraviteAnomalie.WARNING,
                    String.format("GC actif : %.0f ms cumules", gcTime),
                    gcTime,
                    config.getSeuilGcWarning()
            ));
        }

        return Optional.empty();
    }

    private Optional<Anomalie> verifierThreads(List<Metric> metriques) {
        double threadCount = chercherValeur(metriques, "threads.count");

        if (threadCount >= config.getSeuilThreadsErreur()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.FUITE_THREADS,
                    GraviteAnomalie.ERROR,
                    String.format("Trop de threads : %.0f", threadCount),
                    threadCount,
                    config.getSeuilThreadsErreur()
            ));
        }

        if (threadCount >= config.getSeuilThreadsWarning()) {
            return Optional.of(new Anomalie(
                    TypeAnomalie.FUITE_THREADS,
                    GraviteAnomalie.WARNING,
                    String.format("Beaucoup de threads : %.0f", threadCount),
                    threadCount,
                    config.getSeuilThreadsWarning()
            ));
        }

        return Optional.empty();
    }

    /**
     * Cherche la valeur d'une metrique par son nom.
     */
    private double chercherValeur(List<Metric> metriques, String nom) {
        return metriques.stream()
                .filter(m -> m.nom().equals(nom))
                .findFirst()
                .map(Metric::valeur)
                .orElse(0.0);
    }
}
