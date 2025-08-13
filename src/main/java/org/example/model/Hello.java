package org.example.model;

import java.time.LocalTime;

public class Hello {

    private String message;
    private LocalTime time;

    public String getMessage() {
        return message;
    }

    public Hello setMessage(String message) {
        this.message = message;
        return this;
    }

    public LocalTime getTime() {
        return time;
    }

    public Hello setTime(LocalTime time) {
        this.time = time;
        return this;
    }
}
