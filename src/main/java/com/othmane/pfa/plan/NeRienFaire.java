package com.othmane.pfa.plan;

/**
 * Decision : ne rien faire (anomalie ignoree).
 */
public record NeRienFaire(String raison) implements Decision {
    
    @Override
    public String description() {
        return "Aucune action : " + raison;
    }
}
