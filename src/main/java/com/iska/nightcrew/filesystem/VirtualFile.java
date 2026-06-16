package com.iska.nightcrew.filesystem;

public class VirtualFile {
    private final String name;
    private final String content;

    public VirtualFile(String name, String content) {
        this.name = name;
        this.content = content;
    }

    public String getName(){
        return name;
    }

    public String getContent(){
        return content;
    }
}
