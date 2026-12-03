package com.codurance.training.tasks;

import java.time.LocalDate;

public final class Task {
    private final Identificador id;
    private final String description;
    private final LocalDate creationDate;
    private boolean done;
    private LocalDate deadline;

    public Task(Identificador id, String description, boolean done) {
        this.id = id;
        this.description = description;
        this.done = done;
        this.creationDate = LocalDate.now();
    }

    public Identificador getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public boolean isDone() {
        return done;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
