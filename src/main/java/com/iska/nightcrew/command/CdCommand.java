package com.iska.nightcrew.command;

import com.iska.nightcrew.engine.Session;
import com.iska.nightcrew.filesystem.VirtualFile;
import com.iska.nightcrew.filesystem.VirtualFolder;

public class CdCommand implements Command {
    private Session session;

    public CdCommand(Session session) {
        this.session = session;
    }

    @Override
    public String getName() {
        return "cd";
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0){
            System.out.println("Please enter the name of the folder you would like to cd");
            return;
        }

        var currentFolder = session.getVirtualFolder();
        var child = currentFolder.findChild(args[0]);
        if(child == null) {
            System.out.println("No such file or directory: " + args[0]);
            return;
        }

        if (child instanceof VirtualFile){
            System.out.println(child.getName() + " is a file");
            return;
        }

        session.setVirtualFolder((VirtualFolder) child);
    }
}
