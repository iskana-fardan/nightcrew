package com.iska.nightcrew.command;

public interface Command {
    String getName();

    void execute(String[] args);
}
