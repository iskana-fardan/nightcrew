package com.iska.nightcrew.command;

public class CdCommand implements Command {

    @Override
    public String getName() {
        return "cd";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("Cd command executed");
    }
}
