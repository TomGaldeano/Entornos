package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertThrows;

public final class IdentificadorTest {
    @Test
    public void parsesLongValues() {
        Identificador id = Identificador.parse("2147483648");

        assertEquals("2147483648", id.value());
    }

    @Test
    public void acceptsAlphanumericIdentifiers() {
        assertEquals("taskA12", Identificador.parse("taskA12").value());
    }

    @Test
    public void rejectsWhitespaceAndSpecialCharacters() {
        assertThrows(IllegalArgumentException.class, () -> Identificador.parse("task A"));
        assertThrows(IllegalArgumentException.class, () -> Identificador.parse("task-1"));
        assertThrows(IllegalArgumentException.class, () -> Identificador.parse(""));
    }

    @Test
    public void identifiersWithTheSameValueAreEqualAndHaveTheSameHashCode() {
        Identificador first = Identificador.of(42);
        Identificador second = Identificador.parse("42");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    public void identifiersWithDifferentValuesAreNotEqual() {
        assertNotEquals(Identificador.of(1), Identificador.of(2));
    }

    @Test
    public void formatsTheValueAsText() {
        assertEquals("42", Identificador.of(42).toString());
    }
}
