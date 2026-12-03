package com.codurance.training.tasks;

import java.util.Objects;

public final class Identificador {
    private final long value;

    private Identificador(long value) {
        this.value = value;
    }

    public static Identificador of(long value) {
        return new Identificador(value);
    }

    public static Identificador parse(String value) {
        return of(Long.parseLong(value));
    }

    public long value() {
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
        return value == identificador.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return Long.toString(value);
    }
}
