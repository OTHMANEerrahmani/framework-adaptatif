package com.othmane.pfa.Analyze;

public enum GraviteAnomalie {
    /** Anomalie mineure, pas d'action immediate requise. */
    INFO,
    /** Anomalie moderée, une action est recommandée. */
    WARNING,
    /** Anomalie qui necessite une action rapide. */
    ERROR,
    /** Anomalie critique, une action immédiate est requise. */
    CRITICAL;
}
