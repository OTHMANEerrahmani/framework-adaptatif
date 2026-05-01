package com.othmane.pfa.monitoring;

import java.util.List;

public interface MetricsCollector {
    List<Metric> collecter();

    String nom();
}
