package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public final class CommandTest {
    @Test
    public void parsesShowAndHelpCommands() {
        Command show = Command.parse("show");
        Command help = Command.parse("help");

        assertEquals(Command.Type.SHOW, show.type());
        assertEquals(Command.Type.HELP, help.type());
    }

    @Test
    public void parsesProjectCreation() {
        Command command = Command.parse("add project Personal");

        assertEquals(Command.Type.ADD_PROJECT, command.type());
        assertEquals(new Proyecto("Personal"), command.proyecto());
        assertNull(command.description());
        assertNull(command.identificador());
    }

    @Test
    public void parsesTaskCreationAndKeepsDescriptionSpaces() {
        Command command = Command.parse("add task Personal Buy milk and bread");

        assertEquals(Command.Type.ADD_TASK, command.type());
        assertEquals(new Proyecto("Personal"), command.proyecto());
        assertEquals("Buy milk and bread", command.description());
        assertNull(command.identificador());
    }

    @Test
    public void parsesCheckAndUncheckCommands() {
        Command check = Command.parse("check 12");
        Command uncheck = Command.parse("uncheck 13");

        assertEquals(Command.Type.CHECK, check.type());
        assertEquals(Identificador.of(12), check.identificador());
        assertEquals(Command.Type.UNCHECK, uncheck.type());
        assertEquals(Identificador.of(13), uncheck.identificador());
    }

    @Test
    public void identifiesUnknownCommands() {
        Command command = Command.parse("launch");

        assertEquals(Command.Type.UNKNOWN, command.type());
        assertEquals("launch", command.name());
    }

    @Test
    public void ignoresUnknownAddSubcommands() {
        Command command = Command.parse("add something else");

        assertEquals(Command.Type.IGNORED_ADD, command.type());
    }
}
