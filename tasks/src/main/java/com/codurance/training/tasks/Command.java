package com.codurance.training.tasks;

import java.time.LocalDate;

final class Command {
    private final Type type;
    private final String name;
    private final Proyecto proyecto;
    private final String description;
    private final Identificador identificador;
    private final LocalDate deadline;
    private final Identificador taskId;

    private Command(Type type, String name, Proyecto proyecto,
                    String description, Identificador identificador, LocalDate deadline,
                    Identificador taskId) {
        this.type = type;
        this.name = name;
        this.proyecto = proyecto;
        this.description = description;
        this.identificador = identificador;
        this.deadline = deadline;
        this.taskId = taskId;
    }

    static Command parse(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String name = commandRest[0];
        switch (name) {
            case "show":
                return new Command(Type.SHOW, name, null, null, null, null, null);
            case "view":
                if (commandRest.length < 2) {
                    return new Command(Type.UNKNOWN, name, null, null, null, null, null);
                }
                return parseView(commandRest[1]);
            case "help":
                return new Command(Type.HELP, name, null, null, null, null, null);
            case "today":
                return new Command(Type.TODAY, name, null, null, null, null, null);
            case "check":
                return commandWithId(Type.CHECK, name, commandRest[1]);
            case "uncheck":
                return commandWithId(Type.UNCHECK, name, commandRest[1]);
            case "delete":
                if (commandRest.length < 2) {
                    return invalidIdCommand(name);
                }
                return commandWithId(Type.DELETE, name, commandRest[1]);
            case "deadline":
                return parseDeadline(commandRest[1]);
            case "add":
                return parseAdd(commandRest[1]);
            default:
                return new Command(Type.UNKNOWN, name, null, null, null, null, null);
        }
    }

    Type type() {
        return type;
    }

    String name() {
        return name;
    }

    Proyecto proyecto() {
        return proyecto;
    }

    String description() {
        return description;
    }

    Identificador identificador() {
        return identificador;
    }

    LocalDate deadline() {
        return deadline;
    }

    Identificador taskId() {
        return taskId;
    }

    private static Command parseAdd(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        if (subcommandRest[0].equals("project")) {
            return new Command(Type.ADD_PROJECT, "add", new Proyecto(subcommandRest[1]),
                null, null, null, null);
        }
        if (subcommandRest[0].equals("task")) {
            String[] projectAndTask = subcommandRest[1].split(" ", 2);
            if (projectAndTask.length < 2) {
                return invalidIdCommand();
            }
            String[] taskDetails = projectAndTask[1].split(" ", 2);
            if (taskDetails[0].equals("--id")) {
                if (taskDetails.length < 2) {
                    return invalidIdCommand();
                }
                String[] idAndDescription = taskDetails[1].split(" ", 2);
                if (idAndDescription.length < 2) {
                    return invalidIdCommand();
                }
                return commandWithTaskId(projectAndTask[0], idAndDescription[0], idAndDescription[1]);
            }
            return new Command(Type.ADD_TASK, "add", new Proyecto(projectAndTask[0]),
                projectAndTask[1], null, null, null);
        }
        return new Command(Type.IGNORED_ADD, "add", null, null, null, null, null);
    }

    private static Command parseView(String commandLine) {
        if (commandLine.equals("by date")) {
            return new Command(Type.VIEW_BY_DATE, "view", null, null, null, null, null);
        }
        if (commandLine.equals("by deadline")) {
            return new Command(Type.VIEW_BY_DEADLINE, "view", null, null, null, null, null);
        }
        if (commandLine.equals("by project")) {
            return new Command(Type.VIEW_BY_PROJECT, "view", null, null, null, null, null);
        }
        return new Command(Type.UNKNOWN, "view", null, null, null, null, null);
    }

    private static Command parseDeadline(String commandLine) {
        String[] idAndDate = commandLine.split(" ", 2);
        Identificador id;
        try {
            id = Identificador.parse(idAndDate[0]);
        } catch (IllegalArgumentException exception) {
            return invalidIdCommand();
        }
        return new Command(Type.DEADLINE, "deadline", null, null,
            id, LocalDate.parse(idAndDate[1]), null);
    }

    private static Command commandWithId(Type type, String name, String idValue) {
        try {
            return new Command(type, name, null, null,
                Identificador.parse(idValue), null, null);
        } catch (IllegalArgumentException exception) {
            return invalidIdCommand(name);
        }
    }

    private static Command commandWithTaskId(String project, String id, String description) {
        try {
            return new Command(Type.ADD_TASK, "add", new Proyecto(project), description,
                null, null, Identificador.parse(id));
        } catch (IllegalArgumentException exception) {
            return invalidIdCommand("add");
        }
    }

    private static Command invalidIdCommand() {
        return invalidIdCommand("add");
    }

    private static Command invalidIdCommand(String name) {
        return new Command(Type.INVALID_ID, name, null, null, null, null, null);
    }

    enum Type {
        SHOW,
        VIEW_BY_DATE,
        VIEW_BY_DEADLINE,
        VIEW_BY_PROJECT,
        HELP,
        TODAY,
        CHECK,
        UNCHECK,
        DELETE,
        DEADLINE,
        ADD_PROJECT,
        ADD_TASK,
        IGNORED_ADD,
        UNKNOWN,
        INVALID_ID
    }
}
