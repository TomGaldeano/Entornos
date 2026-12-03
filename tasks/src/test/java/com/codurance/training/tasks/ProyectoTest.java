package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public final class ProyectoTest {
    @Test
    public void projectsWithTheSameNameAreEqualAndHaveTheSameHashCode() {
        Proyecto first = new Proyecto("Personal");
        Proyecto second = new Proyecto("Personal");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    public void projectsWithDifferentNamesAreNotEqual() {
        assertNotEquals(new Proyecto("Personal"), new Proyecto("Work"));
    }

    @Test
    public void exposesItsNameAsValueAndText() {
        Proyecto project = new Proyecto("Personal");

        assertEquals("Personal", project.value());
        assertEquals("Personal", project.toString());
    }
}
