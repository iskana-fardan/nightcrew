package com.iska.nightcrew.command;

import com.iska.nightcrew.filesystem.VirtualFile;
import com.iska.nightcrew.filesystem.VirtualFolder;

public class CatCommand implements Command {

    private VirtualFolder virtualFolder;

    public CatCommand(VirtualFolder virtualFolder) {
        this.virtualFolder = virtualFolder;
    }

    @Override
    public String getName() {
        return "cat";
    }

    @Override
    public void execute(String args[]){
        if(args.length == 0){
            System.out.println("please enter the file name!!!");
            return;
        }
        var file = virtualFolder.findChild(args[0]);
        if(file == null){
            System.out.println("file not found!!!");
            return;
        }
        if (file instanceof VirtualFile vf){
            System.out.println((vf.getContent()));
        }else{
            System.out.println("cat:"+file.getName()+" is a directory" );
        }
    }

}
