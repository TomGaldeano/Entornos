package com.codurance.training.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TaskList {
    private final Map<Proyecto, List<Task>> tasks = new LinkedHashMap<>();
    private long lastId = 0;

    public void addProject(Proyecto name) {
        tasks.put(name, new ArrayList<>());
    }

    public boolean addTask(Proyecto project, String description) {
        List<Task> projectTasks = tasks.get(project);
        if (projectTasks == null) {
            return false;
        }
        projectTasks.add(new Task(nextId(), description, false));
        return true;
    }

    public AddTaskResult addTask(Proyecto project, Identificador id, String description) {
        List<Task> projectTasks = tasks.get(project);
        if (projectTasks == null) {
            return AddTaskResult.PROJECT_NOT_FOUND;
        }
        if (containsTask(id)) {
            return AddTaskResult.ID_ALREADY_EXISTS;
        }
        projectTasks.add(new Task(id, description, false));
        return AddTaskResult.ADDED;
    }

    public boolean setDone(Identificador id, boolean done) {
        for (List<Task> projectTasks : tasks.values()) {
            for (Task task : projectTasks) {
                if (task.getId().equals(id)) {
                    task.setDone(done);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean deleteTask(Identificador id) {
        for (List<Task> projectTasks : tasks.values()) {
            Iterator<Task> iterator = projectTasks.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().getId().equals(id)) {
                    iterator.remove();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean setDeadline(Identificador id, LocalDate deadline) {
        for (List<Task> projectTasks : tasks.values()) {
            for (Task task : projectTasks) {
                if (task.getId().equals(id)) {
                    task.setDeadline(deadline);
                    return true;
                }
            }
        }
        return false;
    }

    public List<Proyecto> projects() {
        return Collections.unmodifiableList(new ArrayList<>(tasks.keySet()));
    }

    public List<Task> tasksFor(Proyecto project) {
        List<Task> projectTasks = tasks.get(project);
        if (projectTasks == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(projectTasks));
    }

    public List<Task> tasksDueOn(LocalDate date) {
        List<Task> dueTasks = new ArrayList<>();
        for (List<Task> projectTasks : tasks.values()) {
            for (Task task : projectTasks) {
                if (!task.isDone() && date.equals(task.getDeadline())) {
                    dueTasks.add(task);
                }
            }
        }
        return Collections.unmodifiableList(dueTasks);
    }

    private Identificador nextId() {
        Identificador id;
        do {
            id = Identificador.of(++lastId);
        } while (containsTask(id));
        return id;
    }

    private boolean containsTask(Identificador id) {
        for (List<Task> projectTasks : tasks.values()) {
            for (Task task : projectTasks) {
                if (task.getId().equals(id)) {
                    return true;
                }
            }
        }
        return false;
    }

    public enum AddTaskResult {
        ADDED,
        PROJECT_NOT_FOUND,
        ID_ALREADY_EXISTS
    }
}
