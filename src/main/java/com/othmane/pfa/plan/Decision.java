package com.othmane.pfa.plan;

/**
 * Une decision prise par le framework en reponse a une anomalie.
 * Les implementations possibles sont fermees (sealed).
 */
public sealed interface Decision permits NeRienFaire, LoggerWarning, AlerterEquipe, PreparerAdaptation {
    
    /**
     * Description lisible de la decision pour les logs.
     */
    String description();
}
