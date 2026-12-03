package com.codurance.training.tasks;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static java.lang.System.lineSeparator;
import static org.junit.Assert.assertTrue;

public final class ApplicationTest {
    private PrintStream originalOut;
    private InputStream originalIn;

    @Before
    public void setUp() {
        originalIn = System.in;
        originalOut = System.out;
    }

    @After
    public void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    @Test
    public void addsAndDisplaysTasks() {
        String output = run("add project Personal", "add task Personal Buy milk", "show", "quit");

        assertTrue(output.contains("Personal" + lineSeparator()
            + "    [ ] 1: Buy milk" + lineSeparator() + lineSeparator()));
    }

    @Test
    public void checksAndUnchecksTasks() {
        String output = run("add project Personal", "add task Personal Buy milk",
            "add task Personal Walk dog", "check 1", "uncheck 2", "show", "quit");

        assertTrue(output.contains("    [x] 1: Buy milk" + lineSeparator()));
        assertTrue(output.contains("    [ ] 2: Walk dog" + lineSeparator()));
    }

    @Test
    public void reportsMissingProjectsAndTasksAndShowsHelp() {
        String output = run("add task Missing Do something", "check 99", "check 2147483648", "help", "quit");

        assertTrue(output.contains("Could not find a project with the name \"Missing\"."));
        assertTrue(output.contains("Could not find a task with an ID of 99."));
        assertTrue(output.contains("Could not find a task with an ID of 2147483648."));
        assertTrue(output.contains("  add task <project name> <task description>" + lineSeparator()));
    }

    @Test
    public void assignsAndDisplaysTaskDeadline() {
        String output = run("add project Personal", "add task Personal Buy milk",
            "deadline 1 2026-12-31", "show", "quit");

        assertTrue(output.contains("    [ ] 1: Buy milk" + lineSeparator()
            + "        Deadline: 2026-12-31" + lineSeparator()));
    }

    @Test
    public void reportsMissingTaskWhenAssigningDeadline() {
        String output = run("deadline 99 2026-12-31", "quit");

        assertTrue(output.contains("Could not find a task with an ID of 99."));
    }

    private String run(String... commands) {
        String input = String.join(lineSeparator(), commands) + lineSeparator();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        System.setOut(new PrintStream(output));

        new TaskListConsole().run();

        return new String(output.toByteArray(), StandardCharsets.UTF_8);
    }
}
