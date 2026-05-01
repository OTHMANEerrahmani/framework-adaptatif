package com.othmane.pfa;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Configuration {

    private final Properties properties = new Properties();

    public Configuration() {
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("framework.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            System.err.println("[CONFIG] Impossible de lire framework.properties : "
                    + e.getMessage());
        }
    }

    /**
     * Recupere l'intervalle de collecte des metriques en secondes.
     * 
     * @return intervalle de collecte en secondes
     */
    public int getIntervalleSecondes() {
        return Integer.parseInt(
                properties.getProperty("monitor.intervalle.secondes", "1"));
    }

    /**
     * Recupere le niveau de verbosite du collecteur.
     * 
     * @return niveau de verbosité
     */
    public String getVerbosite() {
        return properties.getProperty("monitor.verbosite", "INFO");
    }

    /**
     * Determine si le framework doit afficher plus de details.
     * 
     * @return true si le niveau est DEBUG
     */
    public boolean estVerbeux() {
        return "DEBUG".equalsIgnoreCase(getVerbosite());
    }

    public double getSeuilHeapWarning() {
        return Double.parseDouble(properties.getProperty("detecteur.heap.warning", "70.0"));
    }

    public double getSeuilHeapErreur() {
        return Double.parseDouble(properties.getProperty("detecteur.heap.erreur", "85.0"));
    }

    public double getSeuilHeapCritique() {
        return Double.parseDouble(properties.getProperty("detecteur.heap.critique", "95.0"));
    }

    public double getSeuilGcWarning() {
        return Double.parseDouble(properties.getProperty("detecteur.gc.warning", "100.0"));
    }

    public double getSeuilGcErreur() {
        return Double.parseDouble(properties.getProperty("detecteur.gc.erreur", "300.0"));
    }

    public int getSeuilThreadsWarning() {
        return Integer.parseInt(properties.getProperty("detecteur.threads.warning", "50"));
    }

    public int getSeuilThreadsErreur() {
        return Integer.parseInt(properties.getProperty("detecteur.threads.erreur", "100"));
    }
}