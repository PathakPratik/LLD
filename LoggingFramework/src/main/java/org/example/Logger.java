package org.example;

import org.example.LogProcessor.LogProcessor;
import org.example.LogProcessor.LogType;
import org.example.LogSink.SinkManager;

import static org.example.LogManager.buildChainOfLogger;
import static org.example.LogManager.buildObserverChain;

//Singleton Design Pattern
public class Logger {
    private static volatile Logger logger;
    private static LogProcessor chainOfLogger;

    private static SinkManager loggerTarget;

    private Logger(){
        if (logger != null) throw new IllegalStateException("Cannot create more than one logger object");
    }

    public static Logger getInstance() {
        if(logger == null) {
            synchronized (Logger.class) {
                if (logger == null) {
                    logger = new Logger();
                    chainOfLogger = buildChainOfLogger();
                    loggerTarget = buildObserverChain();
                }
            }
        }
        return logger;
    }

    void info(String message){
        chainOfLogger.log(LogType.INFO, message, loggerTarget);
    }

    void error(String message){
        chainOfLogger.log(LogType.ERROR, message, loggerTarget);
    }

    void debug(String message){
        chainOfLogger.log(LogType.DEBUG, message, loggerTarget);
    }

}
