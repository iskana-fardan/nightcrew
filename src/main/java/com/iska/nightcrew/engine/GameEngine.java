package com.iska.nightcrew.engine;

import com.iska.nightcrew.command.Command;
import com.iska.nightcrew.command.EchoCommand;
import com.iska.nightcrew.command.ExitCommand;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class GameEngine {
        public void startGame(){
            Scanner scanner = new Scanner(System.in);

            List<Command> commands = new ArrayList<>();

            commands.add(new EchoCommand());
            commands.add(new ExitCommand());

            while (true) {

                System.out.print("nightcrew > ");

                String line = scanner.nextLine();

                String[] parts = line.split(" ");

                String commandName = parts[0];

                String[] commandArgs = Arrays.copyOfRange(parts,1 , parts.length);

                for(Command command : commands){
                    if(commandName.equals(command.getName())){
                        command.execute(commandArgs);
                    }
                }
            }
        }

}
