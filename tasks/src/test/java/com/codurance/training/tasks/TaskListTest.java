package com.codurance.training.tasks;

import java.time.LocalDate;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class TaskListTest {
    @Test
    public void addsTasksToExistingProjectsWithSequentialIds() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);

        assertTrue(taskList.addTask(project, "Buy milk"));
        assertTrue(taskList.addTask(project, "Walk dog"));

        List<Task> tasks = taskList.tasksFor(project);
        assertEquals(2, tasks.size());
        assertEquals(Identificador.of(1), tasks.get(0).getId());
        assertEquals(Identificador.of(2), tasks.get(1).getId());
    }

    @Test
    public void rejectsTasksForProjectsThatDoNotExist() {
        TaskList taskList = new TaskList();

        assertFalse(taskList.addTask(new Proyecto("Missing"), "Do something"));
    }

    @Test
    public void changesTaskCompletionAndReportsUnknownIds() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);
        taskList.addTask(project, "Buy milk");

        assertTrue(taskList.setDone(Identificador.of(1), true));
        assertTrue(taskList.tasksFor(project).get(0).isDone());
        assertFalse(taskList.setDone(Identificador.of(99), true));
    }

    @Test
    public void assignsDeadlineToTaskAndReportsUnknownIds() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);
        taskList.addTask(project, "Buy milk");
        LocalDate deadline = LocalDate.of(2026, 12, 31);

        assertTrue(taskList.setDeadline(Identificador.of(1), deadline));
        assertEquals(deadline, taskList.tasksFor(project).get(0).getDeadline());
        assertFalse(taskList.setDeadline(Identificador.of(99), deadline));
    }

    @Test
    public void exposesProjectsInInsertionOrder() {
        TaskList taskList = new TaskList();
        taskList.addProject(new Proyecto("Personal"));
        taskList.addProject(new Proyecto("Work"));

        assertEquals(2, taskList.projects().size());
        assertEquals(new Proyecto("Personal"), taskList.projects().get(0));
        assertEquals(new Proyecto("Work"), taskList.projects().get(1));
    }
}
