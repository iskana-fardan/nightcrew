package com.iska.nightcrew.filesystem;

public class VirtualFile implements Node {
    private final String name;
    private final String content;

    public VirtualFile(String name, String content) {
        this.name = name;
        this.content = content;
    }

    @Override
    public String getName(){
        return name;
    }

    public String getContent(){
        return content;
    }
}
