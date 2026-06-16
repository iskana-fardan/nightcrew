package com.iska.nightcrew.filesystem;

import java.util.ArrayList;
import java.util.List;

public class VirtualFolder {
    private  String name;

    private List<VirtualFile> virtualFiles = new ArrayList<>();

    public VirtualFolder(String name){
        this.name = name;
    }

    public void addFile(VirtualFile file){
        virtualFiles.add(file);
    }


    public List<VirtualFile> getAllFiles(){
        return virtualFiles;
    }

    public VirtualFile findFile(String name){
        for(VirtualFile file:virtualFiles){
            if(file.getName().equals(name)){
                return file;
            }
        }
        return null;
    }

}
