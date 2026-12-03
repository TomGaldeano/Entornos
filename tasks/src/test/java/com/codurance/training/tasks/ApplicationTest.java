package com.codurance.training.tasks;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static java.lang.System.lineSeparator;
import static org.junit.Assert.assertFalse;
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
    public void viewsTasksByCreationDate() {
        String output = run("add project Personal", "add task Personal Buy milk",
            "view by date", "quit");

        assertTrue(output.contains("Created: " + LocalDate.now() + lineSeparator()));
        assertTrue(output.contains("    [ ] 1: Buy milk" + lineSeparator()));
    }

    @Test
    public void viewsTasksGroupedByDeadlineInDateOrder() {
        String output = run("add project Personal", "add task Personal Later",
            "add task Personal No deadline", "add task Personal Sooner",
            "deadline 1 2026-12-31", "deadline 3 2026-12-01",
            "view by deadline", "quit");

        assertTrue(output.indexOf("Deadline: 2026-12-01") < output.indexOf("Sooner"));
        assertTrue(output.indexOf("Sooner") < output.indexOf("Deadline: 2026-12-31"));
        assertTrue(output.indexOf("Deadline: 2026-12-31") < output.indexOf("Later"));
        assertTrue(output.indexOf("Later") < output.indexOf("No deadline"));
    }

    @Test
    public void viewsTasksByProjectWithTheNewCommand() {
        String output = run("add project Personal", "add task Personal Buy milk",
            "view by project", "quit");

        assertTrue(output.contains("Personal" + lineSeparator()
            + "    [ ] 1: Buy milk" + lineSeparator()));
    }

    @Test
    public void checksAndUnchecksTasks() {
        String output = run("add project Personal", "add task Personal Buy milk",
            "add task Personal Walk dog", "check 1", "uncheck 2", "show", "quit");

        assertTrue(output.contains("    [x] 1: Buy milk" + lineSeparator()));
        assertTrue(output.contains("    [ ] 2: Walk dog" + lineSeparator()));
    }

    @Test
    public void deletesTaskAndReportsUnknownIds() {
        String output = run("add project Personal",
            "add task Personal --id abc12 Delete me",
            "add task Personal Keep me", "delete abc12", "delete 99", "show", "quit");

        assertFalse(output.contains("Delete me"));
        assertTrue(output.contains("Keep me"));
        assertTrue(output.contains("Could not find a task with an ID of 99."));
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

    @Test
    public void todayShowsOnlyPendingTasksDueToday() {
        String today = LocalDate.now().toString();
        String tomorrow = LocalDate.now().plusDays(1).toString();
        String output = run("add project Personal", "add task Personal Due today",
            "add task Personal Already done", "add task Personal Due tomorrow",
            "deadline 1 " + today, "deadline 2 " + today, "check 2",
            "deadline 3 " + tomorrow, "today", "quit");

        assertTrue(output.contains("    [ ] 1: Due today" + lineSeparator()
            + "        Deadline: " + today + lineSeparator()));
        assertFalse(output.contains("Already done"));
        assertFalse(output.contains("Due tomorrow"));
    }

    @Test
    public void usesCustomIdForTaskAndAcceptsItInTaskCommands() {
        String output = run("add project Personal", "add task Personal --id abc12 Buy milk",
            "deadline abc12 2026-12-31", "check abc12", "show", "quit");

        assertTrue(output.contains("    [x] abc12: Buy milk" + lineSeparator()
            + "        Deadline: 2026-12-31" + lineSeparator()));
    }

    @Test
    public void reportsDuplicateAndInvalidCustomIds() {
        String output = run("add project Personal", "add task Personal --id abc1 First",
            "add task Personal --id abc1 Duplicate", "add task Personal --id bad-1 Invalid", "quit");

        assertTrue(output.contains("A task with an ID of abc1 already exists."));
        assertTrue(output.contains("Invalid task ID. Use letters and numbers only."));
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
