package org.example.LogProcessor;

import org.example.LogSink.SinkManager;

public class DebugLogProcessor extends LogProcessor {
    public DebugLogProcessor(LogProcessor logProcessor) {
        super(logProcessor);
    }

    @Override
    public void log(LogType logLevel, String message, SinkManager loggerTarget) {
        if(logLevel.equals(LogType.DEBUG)){
            loggerTarget.update(logLevel, message);
        } else {
            super.log(logLevel, message, loggerTarget);
        }
    }
}
