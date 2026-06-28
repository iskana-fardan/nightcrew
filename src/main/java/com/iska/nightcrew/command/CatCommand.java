package com.iska.nightcrew.command;

import com.iska.nightcrew.engine.Session;
import com.iska.nightcrew.filesystem.VirtualFile;
import com.iska.nightcrew.filesystem.VirtualFolder;

public class CatCommand implements Command {

    private Session session;

    public CatCommand(Session session) {
        this.session = session;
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

        var currentFolder = session.getVirtualFolder();

        var file = currentFolder.findChild(args[0]);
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
