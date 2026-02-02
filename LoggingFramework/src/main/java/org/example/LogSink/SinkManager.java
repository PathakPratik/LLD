package org.example.LogSink;

import org.example.LogProcessor.LogType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Observer Design Pattern
public class SinkManager {
    public HashMap<LogType, List<SinkInterface>> sinksForLogTypes = new HashMap();

    public void addSink(LogType level, SinkInterface sink){
        var sinksForLogType = getSinksForLogType(level);
        if(!sinksForLogType.contains(sink)){
            sinksForLogType.add(sink);
            sinksForLogTypes.put(level, sinksForLogType);
        }
    }

    public void removeSink(LogType level, SinkInterface sink){
        var sinksForLogType = getSinksForLogType(level);
        if(sinksForLogType.contains(sink)){
            sinksForLogType.remove(sink);
            sinksForLogTypes.put(level, sinksForLogType);
        }
    }

    public void update(LogType level, String message){
        for (var sink: getSinksForLogType(level))
        {
            sink.log(message);
        }
    }

    private List<SinkInterface> getSinksForLogType(LogType level){
        return sinksForLogTypes.getOrDefault(level, new ArrayList<>());
    }
}
