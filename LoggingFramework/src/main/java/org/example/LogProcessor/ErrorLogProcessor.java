package org.example.LogProcessor;

import org.example.LogSink.SinkManager;

public class ErrorLogProcessor extends LogProcessor {

    public ErrorLogProcessor(LogProcessor logProcessor) {
        super(logProcessor);
    }

    @Override
    public void log(LogType logLevel, String message, SinkManager loggerTarget) {
        if(logLevel.equals(LogType.ERROR)){
            loggerTarget.update(logLevel, message);
        } else {
            super.log(logLevel, message, loggerTarget);
        }
    }
}
