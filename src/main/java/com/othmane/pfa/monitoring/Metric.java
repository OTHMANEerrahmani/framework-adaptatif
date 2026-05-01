package com.othmane.pfa.monitoring;

import java.time.Instant;

public record Metric(
        String nom,
        double valeur,
        String unite,
        Instant timestamp) {

    public Metric(String nom, double valeur, String unite) {
        this(nom, valeur, unite, Instant.now());
    }
}
