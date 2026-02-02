package org.example.LogProcessor;

import org.example.LogSink.SinkManager;

public class InfoLogProcessor extends LogProcessor {
    public InfoLogProcessor(LogProcessor logProcessor) {
        super(logProcessor);
    }

    @Override
    public void log(LogType logLevel, String message, SinkManager loggerTarget) {
        if (logLevel.equals(LogType.INFO)){
            loggerTarget.update(LogType.INFO, message);
        } else {
            super.log(logLevel, message, loggerTarget);
        }
    }
}
