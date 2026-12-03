package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.LocalDate;

public final class TaskListConsole {
    private static final String QUIT = "quit";

    private final TaskList taskList;
    private final BufferedReader in;
    private final PrintWriter out;

    public static void main(String[] args) {
        new TaskListConsole().run();
    }

    public TaskListConsole() {
        this(new TaskList(), new BufferedReader(new InputStreamReader(System.in)),
            new PrintWriter(System.out));
    }

    TaskListConsole(TaskList taskList, BufferedReader in, PrintWriter out) {
        this.taskList = taskList;
        this.in = in;
        this.out = out;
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
            case TODAY:
                showTasksDueToday();
                break;
            case ADD_PROJECT:
                taskList.addProject(command.proyecto());
                break;
            case ADD_TASK:
                if (command.taskId() == null) {
                    if (!taskList.addTask(command.proyecto(), command.description())) {
                        out.printf("Could not find a project with the name \"%s\".%n",
                            command.proyecto().value());
                    }
                } else {
                    reportTaskCreation(taskList.addTask(command.proyecto(), command.taskId(),
                        command.description()), command.proyecto(), command.taskId());
                }
                break;
            case IGNORED_ADD:
                break;
            case CHECK:
                setDone(command.identificador(), true);
                break;
            case UNCHECK:
                setDone(command.identificador(), false);
                break;
            case DELETE:
                if (!taskList.deleteTask(command.identificador())) {
                    out.printf("Could not find a task with an ID of %s.%n", command.identificador());
                }
                break;
            case DEADLINE:
                if (!taskList.setDeadline(command.identificador(), command.deadline())) {
                    out.printf("Could not find a task with an ID of %s.%n", command.identificador());
                }
                break;
            case HELP:
                help();
                break;
            case INVALID_ID:
                out.println("Invalid task ID. Use letters and numbers only.");
                break;
            default:
                error(command.name());
                break;
        }
    }

    private void show() {
        for (Proyecto project : taskList.projects()) {
            out.println(project);
            for (Task task : taskList.tasksFor(project)) {
                out.printf("    [%c] %s: %s%n", (task.isDone() ? 'x' : ' '),
                    task.getId(), task.getDescription());
                if (task.getDeadline() != null) {
                    out.printf("        Deadline: %s%n", task.getDeadline());
                }
            }
            out.println();
        }
    }

    private void showTasksDueToday() {
        for (Task task : taskList.tasksDueOn(LocalDate.now())) {
            out.printf("    [%c] %s: %s%n", (task.isDone() ? 'x' : ' '),
                task.getId(), task.getDescription());
            out.printf("        Deadline: %s%n", task.getDeadline());
        }
    }

    private void setDone(Identificador id, boolean done) {
        if (!taskList.setDone(id, done)) {
            out.printf("Could not find a task with an ID of %s.%n", id);
        }
    }

    private void reportTaskCreation(TaskList.AddTaskResult result, Proyecto project, Identificador id) {
        if (result == TaskList.AddTaskResult.PROJECT_NOT_FOUND) {
            out.printf("Could not find a project with the name \"%s\".%n", project.value());
        } else if (result == TaskList.AddTaskResult.ID_ALREADY_EXISTS) {
            out.printf("A task with an ID of %s already exists.%n", id);
        }
    }

    private void help() {
        out.println("Commands:");
        out.println("  show");
        out.println("  today");
        out.println("  add project <project name>");
        out.println("  add task <project name> <task description>");
        out.println("  add task <project name> --id <ID> <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  delete <task ID>");
        out.println("  deadline <task ID> <yyyy-MM-dd>");
        out.println();
    }

    private void error(String command) {
        out.printf("I don't know what the command \"%s\" is.%n", command);
    }
}
