package org.example.LogSink;

public class Database implements SinkInterface {

    @Override
    public void log(String message) {
        System.out.println("Saved to Database: " + message);
    }
}
