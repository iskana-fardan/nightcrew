package com.iska.nightcrew.engine;

import com.iska.nightcrew.command.*;
import com.iska.nightcrew.filesystem.VirtualFile;
import com.iska.nightcrew.filesystem.VirtualFolder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class GameEngine {
        public void startGame(){
            //            filesystem
            var root = new VirtualFolder("/");
            var session = new Session(root);

            var readme = new VirtualFile("readme.txt", "this is a readme file");
            var mission = new VirtualFile("mission.txt", "this is a mission file");
            var contracts = new VirtualFolder("contracts");
            var contract01 = new VirtualFile("contract01.txt", "this is a contract01 file");
            var token = new VirtualFile(".token", "this is a token file");

            root.addChild(readme);
            root.addChild(mission);
            contracts.addChild(contract01);
            root.addChild(contracts);
            root.addChild(token);




            Scanner scanner = new Scanner(System.in);

            List<Command> commands = new ArrayList<>();

            commands.add(new EchoCommand());
            commands.add(new ExitCommand());
            commands.add(new LsCommand(session));
            commands.add(new CatCommand(session));
            commands.add(new CdCommand(session));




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
