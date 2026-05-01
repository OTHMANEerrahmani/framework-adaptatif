package com.othmane.pfa;

import java.lang.instrument.Instrumentation;

import com.othmane.pfa.Analyze.Anomalie;
import com.othmane.pfa.Analyze.TypeAnomalie;
import com.othmane.pfa.monitoring.JmxMetricsCollector;
import com.othmane.pfa.monitoring.MonitorService;

/**
 * Agent pour charger le framework au demarrage de la JVM.
 */
public class FrameworkAgent {
    /**
     * Methode executee au demarrage.
     * 
     * @param agentArgs arguments de l'agent
     * @param inst      instance d'instrumentation
     */
    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("=========================================");
        System.out.println(" Framework auto-adaptatif demarre");
        System.out.println(" Version 2.0 - Sprint 2 termine");
        System.out.println("=========================================");
        Configuration config = new Configuration();
        MonitorService monitor = new MonitorService(config); // <- on passe la config
        monitor.enregistrerCollecteur(new JmxMetricsCollector());
        monitor.demarrer(config.getIntervalleSecondes());
    }

    // Configuration config = new Configuration();

    // MonitorService monitor = new MonitorService();
    // monitor.enregistrerCollecteur(new JmxMetricsCollector());
    // monitor.demarrer(config.getIntervalleSecondes());
    // }

    // /**
    // * Peux etre appele par une application pour activer le monitoring.
    // */
    // public static void demarrerManuellement() {
    // Configuration config = new Configuration();
    // MonitorService monitor = new MonitorService();
    // monitor.enregistrerCollecteur(new JmxMetricsCollector());
    // monitor.demarrer(config.getIntervalleSecondes());
    // }

    // public static void main(String[] args) {
    // // Test rapide de nos nouvelles classes
    // Anomalie anomalie = new Anomalie(
    // TypeAnomalie.SATURATION_MEMOIRE,
    // GraviteAnomalie.WARNING,
    // "Heap a 85% de la capacite",
    // 850.0,
    // 819.0);
    // System.out.println("Test des nouvelles classes :");
    // System.out.println(anomalie.formatLog());
    // System.out.println("Type : " + anomalie.type());
    // System.out.println("Gravite : " + anomalie.gravite());
    // System.out.println("Timestamp : " + anomalie.timestamp());
    // }

}
