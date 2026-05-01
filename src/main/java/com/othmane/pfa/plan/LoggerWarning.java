package com.othmane.pfa.plan;

/**
 * Decision : logger un avertissement dans la console.
 */
public record LoggerWarning(String message) implements Decision {
    
    @Override
    public String description() {
        return "Logger un warning : " + message;
    }
}
