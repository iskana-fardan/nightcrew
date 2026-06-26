package com.iska.nightcrew.command;

import com.iska.nightcrew.filesystem.Node;
import com.iska.nightcrew.filesystem.VirtualFolder;

public class LsCommand implements Command {

    private VirtualFolder virtualFolder;


    public LsCommand(VirtualFolder virtualFolder) {
        this.virtualFolder = virtualFolder;
    }

    @Override
    public String getName() {
        return "ls";
    }

    @Override
    public void execute(String args[]){
        for(Node child: virtualFolder.getChildren()){
            System.out.println(child.getName());
        }
    }
}
