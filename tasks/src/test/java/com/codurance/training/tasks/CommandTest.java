package com.codurance.training.tasks;

import java.time.LocalDate;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public final class CommandTest {
    @Test
    public void parsesShowAndHelpCommands() {
        Command legacyShow = Command.parse("show");
        Command show = Command.parse("view by project");
        Command date = Command.parse("view by date");
        Command deadline = Command.parse("view by deadline");
        Command help = Command.parse("help");
        Command today = Command.parse("today");

        assertEquals(Command.Type.SHOW, legacyShow.type());
        assertEquals(Command.Type.VIEW_BY_PROJECT, show.type());
        assertEquals(Command.Type.VIEW_BY_DATE, date.type());
        assertEquals(Command.Type.VIEW_BY_DEADLINE, deadline.type());
        assertEquals(Command.Type.HELP, help.type());
        assertEquals(Command.Type.TODAY, today.type());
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
    public void parsesCustomTaskIdAndDescription() {
        Command command = Command.parse("add task Personal --id taskA12 Buy milk");

        assertEquals(Command.Type.ADD_TASK, command.type());
        assertEquals(new Proyecto("Personal"), command.proyecto());
        assertEquals(Identificador.of("taskA12"), command.taskId());
        assertEquals("Buy milk", command.description());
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
    public void parsesDeleteCommand() {
        Command command = Command.parse("delete taskA12");

        assertEquals(Command.Type.DELETE, command.type());
        assertEquals(Identificador.of("taskA12"), command.identificador());
    }

    @Test
    public void parsesDeadlineCommand() {
        Command command = Command.parse("deadline 12 2026-12-31");

        assertEquals(Command.Type.DEADLINE, command.type());
        assertEquals(Identificador.of(12), command.identificador());
        assertEquals(LocalDate.of(2026, 12, 31), command.deadline());
    }

    @Test
    public void identifiesUnknownCommands() {
        Command command = Command.parse("launch");

        assertEquals(Command.Type.UNKNOWN, command.type());
        assertEquals("launch", command.name());
    }

    @Test
    public void rejectsInvalidCustomIds() {
        Command command = Command.parse("add task Personal --id task-1 Buy milk");

        assertEquals(Command.Type.INVALID_ID, command.type());
    }

    @Test
    public void ignoresUnknownAddSubcommands() {
        Command command = Command.parse("add something else");

        assertEquals(Command.Type.IGNORED_ADD, command.type());
    }
}
