package com.othmane.pfa.Analyze;

public enum TypeAnomalie {
    /** Le heap depasse un seuil critique d'utilisation. */
    SATURATION_MEMOIRE,
    /** Le GC se declenche trop souvent. */
    PRESSION_GC,
    /** LE nombre de threads grimpe anormalement */
    FUITE_THREADS,
}
