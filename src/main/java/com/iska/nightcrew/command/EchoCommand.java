package com.iska.nightcrew.command;

public class EchoCommand implements Command {
    @Override
    public String getName() {
        return "echo";
    }

    @Override
    public void execute(String[] args){
        for(String arg : args){
            System.out.print(arg + " ");
        }

        System.out.println();
    }
}
