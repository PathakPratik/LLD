package org.example;

import org.example.LogProcessor.*;
import org.example.LogSink.Console;
import org.example.LogSink.Database;
import org.example.LogSink.File;
import org.example.LogSink.SinkManager;

public class LogManager {
    protected static LogProcessor buildChainOfLogger() {
        return new InfoLogProcessor(new DebugLogProcessor( new ErrorLogProcessor(null)));
    }

    protected static SinkManager buildObserverChain() {
        SinkManager sinkManager = new SinkManager();

        Console console = new Console();
        sinkManager.addSink(LogType.INFO, console);
        sinkManager.addSink(LogType.DEBUG, console);

        File file = new File();
        sinkManager.addSink(LogType.INFO, file);
        sinkManager.addSink(LogType.DEBUG, file);
        sinkManager.addSink(LogType.ERROR, file);

        Database database = new Database();
        sinkManager.addSink(LogType.ERROR, database);
        return sinkManager;
    }
}
