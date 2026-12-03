package com.codurance.training.tasks;

import java.time.LocalDate;
import org.junit.Test;

import java.util.List;
import java.util.Map;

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
    public void addsCustomIdsAndRejectsDuplicateIds() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);

        assertEquals(TaskList.AddTaskResult.ADDED,
            taskList.addTask(project, Identificador.of("taskA12"), "Buy milk"));
        assertEquals(TaskList.AddTaskResult.ID_ALREADY_EXISTS,
            taskList.addTask(project, Identificador.of("taskA12"), "Walk dog"));
        assertEquals(Identificador.of("taskA12"), taskList.tasksFor(project).get(0).getId());
    }

    @Test
    public void generatedIdsSkipCustomIdsThatWouldOtherwiseCollide() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);
        taskList.addTask(project, Identificador.of("1"), "Custom one");

        assertTrue(taskList.addTask(project, "Generated"));

        assertEquals(Identificador.of("2"), taskList.tasksFor(project).get(1).getId());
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
    public void deletesTaskAndReportsUnknownIds() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);
        taskList.addTask(project, "Delete me");
        taskList.addTask(project, "Keep me");

        assertTrue(taskList.deleteTask(Identificador.of(1)));
        assertFalse(taskList.deleteTask(Identificador.of(99)));
        assertEquals(1, taskList.tasksFor(project).size());
        assertEquals("Keep me", taskList.tasksFor(project).get(0).getDescription());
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
    public void returnsOnlyPendingTasksDueOnTheRequestedDate() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        LocalDate today = LocalDate.of(2026, 12, 3);
        taskList.addProject(project);
        taskList.addTask(project, "Due today");
        taskList.addTask(project, "Already done");
        taskList.addTask(project, "Due tomorrow");
        taskList.addTask(project, "No deadline");
        taskList.setDeadline(Identificador.of(1), today);
        taskList.setDeadline(Identificador.of(2), today);
        taskList.setDone(Identificador.of(2), true);
        taskList.setDeadline(Identificador.of(3), today.plusDays(1));

        List<Task> dueTasks = taskList.tasksDueOn(today);

        assertEquals(1, dueTasks.size());
        assertEquals("Due today", dueTasks.get(0).getDescription());
    }

    @Test
    public void groupsTasksByCreationDate() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);
        taskList.addTask(project, "First");
        taskList.addTask(project, "Second");

        Map<LocalDate, List<Task>> tasksByDate = taskList.tasksByCreationDate();

        assertEquals(1, tasksByDate.size());
        assertEquals(LocalDate.now(), tasksByDate.keySet().iterator().next());
        assertEquals(2, tasksByDate.values().iterator().next().size());
    }

    @Test
    public void sortsTasksByDeadlineWithTasksWithoutDeadlineLast() {
        TaskList taskList = new TaskList();
        Proyecto project = new Proyecto("Personal");
        taskList.addProject(project);
        taskList.addTask(project, "Later");
        taskList.addTask(project, "No deadline");
        taskList.addTask(project, "Sooner");
        taskList.setDeadline(Identificador.of(1), LocalDate.of(2026, 12, 31));
        taskList.setDeadline(Identificador.of(3), LocalDate.of(2026, 12, 1));

        List<Task> sortedTasks = taskList.tasksByDeadline();

        assertEquals("Sooner", sortedTasks.get(0).getDescription());
        assertEquals("Later", sortedTasks.get(1).getDescription());
        assertEquals("No deadline", sortedTasks.get(2).getDescription());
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
