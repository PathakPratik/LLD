package org.example.LogProcessor;

import org.example.LogSink.SinkManager;

// Chain of Responsibility Design Pattern
public abstract class LogProcessor {
    LogProcessor nextProcessor;

    LogProcessor(LogProcessor logProcessor){
        this.nextProcessor = logProcessor;
    }

    public void log(LogType logLevel, String message, SinkManager loggerTarget){
        if (nextProcessor != null) {
            nextProcessor.log(logLevel, message, loggerTarget);
        }
    }
}
