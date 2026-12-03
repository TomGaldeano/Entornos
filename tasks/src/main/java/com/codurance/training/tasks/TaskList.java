package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TaskList {
    private static final String QUIT = "quit";

    private final Map<Proyecto, List<Task>> tasks = new LinkedHashMap<>();
    private final BufferedReader in;
    private final PrintWriter out;

    private long lastId = 0;

    public static void main(String[] args) throws Exception {
        new TaskList().run();
    }

    public TaskList() {
        this.in = new BufferedReader(new InputStreamReader(System.in));
        this.out = new PrintWriter(System.out);
    }

    public void run() {
        while (true) {
            out.print("> ");
            out.flush();
            String command;
            try {
                command = in.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (command.equals(QUIT)) {
                break;
            }
            execute(command);
        }
    }

    private void execute(String commandLine) {
        Command command = Command.parse(commandLine);
        switch (command.type()) {
            case SHOW:
                show();
                break;
            case ADD_PROJECT:
                addProject(command.proyecto());
                break;
            case ADD_TASK:
                addTask(command.proyecto(), command.description());
                break;
            case IGNORED_ADD:
                break;
            case CHECK:
                setDone(command.identificador(), true);
                break;
            case UNCHECK:
                setDone(command.identificador(), false);
                break;
            case HELP:
                help();
                break;
            default:
                error(command.name());
                break;
        }
    }

    private void show() {
        for (Map.Entry<Proyecto, List<Task>> project : tasks.entrySet()) {
            out.println(project.getKey());
            for (Task task : project.getValue()) {
                out.printf("    [%c] %d: %s%n", (task.isDone() ? 'x' : ' '),
                    task.getId().value(), task.getDescription());
            }
            out.println();
        }
    }

    private void addProject(Proyecto name) {
        tasks.put(name, new ArrayList<>());
    }

    private void addTask(Proyecto project, String description) {
        List<Task> projectTasks = tasks.get(project);
        if (projectTasks == null) {
            out.printf("Could not find a project with the name \"%s\".", project.value());
            out.println();
            return;
        }
        projectTasks.add(new Task(nextId(), description, false));
    }

    private void setDone(Identificador id, boolean done) {
        for (Map.Entry<Proyecto, List<Task>> project : tasks.entrySet()) {
            for (Task task : project.getValue()) {
                if (task.getId().equals(id)) {
                    task.setDone(done);
                    return;
                }
            }
        }
        out.printf("Could not find a task with an ID of %s.", id);
        out.println();
    }

    private void help() {
        out.println("Commands:");
        out.println("  show");
        out.println("  add project <project name>");
        out.println("  add task <project name> <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println();
    }

    private void error(String command) {
        out.printf("I don't know what the command \"%s\" is.", command);
        out.println();
    }

    private Identificador nextId() {
        return Identificador.of(++lastId);
    }

}
