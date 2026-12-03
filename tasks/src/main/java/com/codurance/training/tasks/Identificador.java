package com.codurance.training.tasks;

import java.util.Objects;

public final class Identificador {
    private final String value;

    private Identificador(String value) {
        if (value == null || !value.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("Task IDs must contain only letters and numbers.");
        }
        this.value = value;
    }

    public static Identificador of(long value) {
        return new Identificador(Long.toString(value));
    }

    public static Identificador of(String value) {
        return new Identificador(value);
    }

    public static Identificador parse(String value) {
        return of(value);
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Identificador)) {
            return false;
        }
        Identificador identificador = (Identificador) other;
        return value.equals(identificador.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
