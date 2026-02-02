package org.example.LogProcessor;

import lombok.Getter;

public enum LogType {
    INFO("INFO"),
    DEBUG("DEBUG"),
    ERROR("ERROR");

    private final @Getter String type;

    private LogType(String type) {
        this.type = type;
    }
}
