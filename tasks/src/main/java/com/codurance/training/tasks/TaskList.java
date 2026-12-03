package com.codurance.training.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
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
        return Identificador.of(++lastId);
    }
}
