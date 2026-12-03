package com.codurance.training.tasks;

import java.time.LocalDate;

final class Command {
    private final Type type;
    private final String name;
    private final Proyecto proyecto;
    private final String description;
    private final Identificador identificador;
    private final LocalDate deadline;

    private Command(Type type, String name, Proyecto proyecto,
                    String description, Identificador identificador, LocalDate deadline) {
        this.type = type;
        this.name = name;
        this.proyecto = proyecto;
        this.description = description;
        this.identificador = identificador;
        this.deadline = deadline;
    }

    static Command parse(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String name = commandRest[0];
        switch (name) {
            case "show":
                return new Command(Type.SHOW, name, null, null, null, null);
            case "help":
                return new Command(Type.HELP, name, null, null, null, null);
            case "today":
                return new Command(Type.TODAY, name, null, null, null, null);
            case "check":
                return new Command(Type.CHECK, name, null, null,
                    Identificador.parse(commandRest[1]), null);
            case "uncheck":
                return new Command(Type.UNCHECK, name, null, null,
                    Identificador.parse(commandRest[1]), null);
            case "deadline":
                return parseDeadline(commandRest[1]);
            case "add":
                return parseAdd(commandRest[1]);
            default:
                return new Command(Type.UNKNOWN, name, null, null, null, null);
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

    private static Command parseAdd(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        if (subcommandRest[0].equals("project")) {
            return new Command(Type.ADD_PROJECT, "add", new Proyecto(subcommandRest[1]),
                null, null, null);
        }
        if (subcommandRest[0].equals("task")) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            return new Command(Type.ADD_TASK, "add", new Proyecto(projectTask[0]),
                projectTask[1], null, null);
        }
        return new Command(Type.IGNORED_ADD, "add", null, null, null, null);
    }

    private static Command parseDeadline(String commandLine) {
        String[] idAndDate = commandLine.split(" ", 2);
        return new Command(Type.DEADLINE, "deadline", null, null,
            Identificador.parse(idAndDate[0]), LocalDate.parse(idAndDate[1]));
    }

    enum Type {
        SHOW,
        HELP,
        TODAY,
        CHECK,
        UNCHECK,
        DEADLINE,
        ADD_PROJECT,
        ADD_TASK,
        IGNORED_ADD,
        UNKNOWN
    }
}
