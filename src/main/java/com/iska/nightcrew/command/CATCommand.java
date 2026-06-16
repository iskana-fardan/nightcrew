package com.iska.nightcrew.command;

import com.iska.nightcrew.filesystem.VirtualFile;

import java.util.List;

public class CATCommand implements Command {

    private List<VirtualFile> virtualFiles;

    public CATCommand(List<VirtualFile> virtualFiles){
        this.virtualFiles = virtualFiles;
    }

    @Override
    public String getName() {
        return "cat";
    }

    @Override
    public void execute(String args[]){
        for (VirtualFile virtualFile : virtualFiles) {
            if(args[0].equals(virtualFile.getName())){
                System.out.println(virtualFile.getContent());
            }
        }
    }

}
