package com.othmane.pfa.plan;

import com.othmane.pfa.Analyze.GraviteAnomalie;

/**
 * Decision : declencher une alerte (sera envoyee a une equipe en production).
 */
public record AlerterEquipe(String message, GraviteAnomalie urgence) implements Decision {
    
    @Override
    public String description() {
        return "Alerter equipe (" + urgence + ") : " + message;
    }
}
