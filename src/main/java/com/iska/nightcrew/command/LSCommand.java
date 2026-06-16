package com.iska.nightcrew.command;

import com.iska.nightcrew.filesystem.VirtualFile;

import java.util.ArrayList;
import java.util.List;

public class LSCommand implements Command {

    private List<VirtualFile> virtualFiles;


    public LSCommand(List<VirtualFile> virtualFiles) {
        this.virtualFiles = virtualFiles;
    }

    @Override
    public String getName() {
        return "ls";
    }

    @Override
    public void execute(String args[]){
        for (VirtualFile virtualFile : virtualFiles) {
            System.out.println(virtualFile.getName());
        }
    }
}
