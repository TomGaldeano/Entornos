package com.codurance.training.tasks;

public final class Task {
    private final Identificador id;
    private final String description;
    private boolean done;

    public Task(Identificador id, String description, boolean done) {
        this.id = id;
        this.description = description;
        this.done = done;
    }

    public Identificador getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
