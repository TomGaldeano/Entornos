package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public final class IdentificadorTest {
    @Test
    public void parsesLongValues() {
        Identificador id = Identificador.parse("2147483648");

        assertEquals(2147483648L, id.value());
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
