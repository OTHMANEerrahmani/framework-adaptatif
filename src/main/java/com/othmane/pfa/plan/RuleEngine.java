package com.othmane.pfa.plan;

import com.othmane.pfa.Analyze.Anomalie;
import com.othmane.pfa.Analyze.TypeAnomalie;

/**
 * Phase Plan de la boucle MAPE-K.
 * Transforme une anomalie detectee en une decision a executer.
 */
public class RuleEngine {

    /**
     * Determine quelle decision prendre face a une anomalie.
     */
    public Decision decider(Anomalie anomalie) {
        // Premiere regle : selon la gravite
        return switch (anomalie.gravite()) {
            case INFO -> new NeRienFaire("anomalie INFO ignoree");
            case WARNING -> deciderPourWarning(anomalie);
            case ERROR -> deciderPourErreur(anomalie);
            case CRITICAL -> new AlerterEquipe(
                    anomalie.formatLog(),
                    anomalie.gravite()
            );
        };
    }

    private Decision deciderPourWarning(Anomalie anomalie) {
        // Pour les warnings, on logge simplement
        return new LoggerWarning(anomalie.formatLog());
    }

    private Decision deciderPourErreur(Anomalie anomalie) {
        // Pour les erreurs, on prepare une adaptation selon le type
        return switch (anomalie.type()) {
            case SATURATION_MEMOIRE -> new PreparerAdaptation(
                    TypeAnomalie.SATURATION_MEMOIRE,
                    "Reduire les allocations dans les methodes hot"
            );
            case PRESSION_GC -> new PreparerAdaptation(
                    TypeAnomalie.PRESSION_GC,
                    "Optimiser les allocations des objets temporaires"
            );
            case FUITE_THREADS -> new PreparerAdaptation(
                    TypeAnomalie.FUITE_THREADS,
                    "Limiter la creation de nouveaux threads"
            );
        };
    }
}
