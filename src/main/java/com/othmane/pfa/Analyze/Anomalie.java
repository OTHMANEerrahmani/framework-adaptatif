package com.othmane.pfa.Analyze;

import java.time.Instant;

/**
 * Represente une anomalie detectee par le framework.
 * Immutable : une fois creee, ne peut pas etre modifiee.
 */
public record Anomalie(
        TypeAnomalie type,
        GraviteAnomalie gravite,
        String description,
        double valeurMesuree,
        double seuilDepasse,
        Instant timestamp) {

    /**
     * Constructeur secondaire qui utilise l'instant present.
     */
    public Anomalie(TypeAnomalie type,
            GraviteAnomalie gravite,
            String description,
            double valeurMesuree,
            double seuilDepasse) {
        this(type, gravite, description, valeurMesuree, seuilDepasse, Instant.now());
    }

    /**
     * Affichage lisible pour les logs.
     */
    public String formatLog() {
        return String.format("[%s] %s : %s (mesure=%.1f, seuil=%.1f)",
                gravite, type, description, valeurMesuree, seuilDepasse);
    }
}
