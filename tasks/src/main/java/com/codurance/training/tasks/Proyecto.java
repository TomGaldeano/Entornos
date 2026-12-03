package com.codurance.training.tasks;

import java.util.Objects;

public final class Proyecto {
    private final String value;

    public Proyecto(String value) {
        this.value = Objects.requireNonNull(value, "value");
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Proyecto)) {
            return false;
        }
        Proyecto proyecto = (Proyecto) other;
        return value.equals(proyecto.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value;
    }
}
