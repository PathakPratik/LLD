package org.example.LogSink;

public class Console implements SinkInterface {
    @Override
    public void log(String message) {
        System.out.println("Print to Console: " + message);
    }
}
