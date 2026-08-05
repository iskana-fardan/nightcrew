package com.iska.nightcrew.command;

import com.iska.nightcrew.engine.Session;
import com.iska.nightcrew.filesystem.Node;
import com.iska.nightcrew.filesystem.VirtualFolder;

public class LsCommand implements Command {

    private Session session;


    public LsCommand(Session session) {
        this.session = session;
    }

    @Override
    public String getName() {
        return "ls";
    }

    @Override
    public void execute(String args[]){

        var currentFolder = session.getVirtualFolder();

        for(Node child: currentFolder.getChildren()){
            System.out.println(child.getName());
        }
    }
}























