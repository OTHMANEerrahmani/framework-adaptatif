package com.othmane.pfa;
import java.lang.instrument.Instrumentation;

public class FrameworkAgent {
    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("FrameworkAgent is running...");
    }
}
