package com.othmane.pfa.plan;

import com.othmane.pfa.Analyze.TypeAnomalie;

/**
 * Decision : preparer une adaptation dynamique (sera executee au Sprint 3).
 */
public record PreparerAdaptation(TypeAnomalie cible, String message) implements Decision {
    
    @Override
    public String description() {
        return "Preparer adaptation pour " + cible + " : " + message;
    }
}
