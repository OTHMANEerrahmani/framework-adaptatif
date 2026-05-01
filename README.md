# Framework Auto-Adaptatif

## Description
Le projet **Framework Auto-Adaptatif** est un Agent Java (Java Agent) conçu pour surveiller et collecter des métriques de performance d'une application Java en temps réel. Actuellement, il utilise JMX (Java Management Extensions) pour extraire périodiquement des informations clés telles que l'utilisation de la mémoire, l'activité du Garbage Collector (GC) et l'état des threads.

Ce framework est pensé pour être la base d'un système auto-adaptatif capable de réagir aux changements d'état de l'application surveillée.

## Architecture et Composants

- **`FrameworkAgent`** : La classe principale (Premain-Class) de l'agent. Elle est chargée au démarrage de l'application cible, initialise un planificateur (`ScheduledExecutorService`) et lance la collecte périodique des métriques.
- **`JmxMetricsCollector`** : Le composant responsable de l'interrogation des beans JMX (`MemoryMXBean`, `GarbageCollectorMXBean`, `ThreadMXBean`) pour récupérer les statistiques de l'application.
- **`Configuration` & `MonitorService`** : Classes prévues pour l'évolution future du framework (gestion de la configuration et services de monitoring avancés).

## Prérequis

- **Java Development Kit (JDK) 17** (ou version compatible spécifiée dans le `pom.xml`)
- **Apache Maven** pour la gestion des dépendances et le build du projet

## Compilation et Build

Pour compiler le projet et générer le fichier JAR de l'agent Java, exécutez la commande suivante à la racine du projet :

```bash
mvn clean package
```

Cette commande générera le fichier `framework-adaptatif-1.0-SNAPSHOT.jar` (avec le manifeste configuré correctement) dans le répertoire `target/`.

## Utilisation

Pour utiliser cet agent avec votre application Java, vous devez ajouter l'option `-javaagent` lors du lancement de l'application cible.

```bash
java -javaagent:chemin/vers/target/framework-adaptatif-1.0-SNAPSHOT.jar -jar votre-application.jar
```

L'agent démarrera avant l'application principale et commencera à afficher les métriques collectées dans la console (par défaut toutes les secondes).

---
*Note : Projet développé dans le cadre d'un PFA (Projet de Fin d'Année).*
