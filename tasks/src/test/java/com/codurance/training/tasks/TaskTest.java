package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class TaskTest {
    @Test
    public void storesItsIdAndDescription() {
        Task task = new Task(Identificador.of(7), "Buy milk", false);

        assertEquals(Identificador.of(7), task.getId());
        assertEquals("Buy milk", task.getDescription());
    }

    @Test
    public void changesCompletionState() {
        Task task = new Task(Identificador.of(7), "Buy milk", false);

        assertFalse(task.isDone());
        task.setDone(true);
        assertTrue(task.isDone());
        task.setDone(false);
        assertFalse(task.isDone());
    }
}
