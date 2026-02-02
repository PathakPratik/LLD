package org.example.LogSink;

public class File implements SinkInterface {

    @Override
    public void log(String message) {
        System.out.println("Saved to File: " + message);
    }
}
