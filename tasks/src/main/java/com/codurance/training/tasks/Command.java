package com.codurance.training.tasks;

final class Command {
    private final Type type;
    private final String name;
    private final Proyecto proyecto;
    private final String description;
    private final Identificador identificador;

    private Command(Type type, String name, Proyecto proyecto,
                    String description, Identificador identificador) {
        this.type = type;
        this.name = name;
        this.proyecto = proyecto;
        this.description = description;
        this.identificador = identificador;
    }

    static Command parse(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String name = commandRest[0];
        switch (name) {
            case "show":
                return new Command(Type.SHOW, name, null, null, null);
            case "help":
                return new Command(Type.HELP, name, null, null, null);
            case "check":
                return new Command(Type.CHECK, name, null, null,
                    Identificador.parse(commandRest[1]));
            case "uncheck":
                return new Command(Type.UNCHECK, name, null, null,
                    Identificador.parse(commandRest[1]));
            case "add":
                return parseAdd(commandRest[1]);
            default:
                return new Command(Type.UNKNOWN, name, null, null, null);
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

    private static Command parseAdd(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        if (subcommandRest[0].equals("project")) {
            return new Command(Type.ADD_PROJECT, "add", new Proyecto(subcommandRest[1]),
                null, null);
        }
        if (subcommandRest[0].equals("task")) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            return new Command(Type.ADD_TASK, "add", new Proyecto(projectTask[0]),
                projectTask[1], null);
        }
        return new Command(Type.IGNORED_ADD, "add", null, null, null);
    }

    enum Type {
        SHOW,
        HELP,
        CHECK,
        UNCHECK,
        ADD_PROJECT,
        ADD_TASK,
        IGNORED_ADD,
        UNKNOWN
    }
}
