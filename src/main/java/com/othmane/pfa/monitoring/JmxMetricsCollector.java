package com.othmane.pfa.monitoring;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.ThreadMXBean;
import java.util.ArrayList;
import java.util.List;

public class JmxMetricsCollector implements MetricsCollector {
    private final MemoryMXBean memoryBean;
    private final List<GarbageCollectorMXBean> gcBeans;
    private final ThreadMXBean threadBean;

    public JmxMetricsCollector() {
        this.memoryBean = ManagementFactory.getMemoryMXBean();
        this.gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        this.threadBean = ManagementFactory.getThreadMXBean();
    }

    @Override
    public List<Metric> collecter() {
        List<Metric> metriques = new ArrayList<>();

        // Métriques mémoires
        MemoryUsage heap = memoryBean.getHeapMemoryUsage();
        metriques.add(new Metric("heap.utilise", heap.getUsed() / (1024.0 * 1024.0), "Mo"));
        metriques.add(new Metric("heap.max", heap.getMax() / (1024.0 * 1024.0), "Mo"));

        // Métriques garbage collector
        long gcCount = 0;
        long gcTime = 0;
        for (GarbageCollectorMXBean gc : gcBeans) {
            gcCount += gc.getCollectionCount();
            gcTime += gc.getCollectionTime();
        }
        metriques.add(new Metric("gc.count", gcCount, "cycles"));
        metriques.add(new Metric("gc.time", gcTime, "ms"));

        // Métriques threads
        metriques.add(new Metric("threads.count", threadBean.getThreadCount(), "threads"));
        metriques.add(new Metric("threads.peak", threadBean.getPeakThreadCount(), "threads"));
        return metriques;
    }

    @Override
    public String nom() {
        return "JMX";
    }
}