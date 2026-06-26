package com.iska.nightcrew.filesystem;

import java.util.ArrayList;
import java.util.List;

public class VirtualFolder implements Node {
    private  String name;

    private List<Node> children = new ArrayList<>();

    public VirtualFolder(String name){
        this.name = name;
    }

    public void addChild(Node child){
        children.add(child);
    }

    public List<Node> getChildren(){
        return children;
    }

    @Override
    public String getName() {
        return name;
    }



    public Node findChild(String name){
        for(Node child:children){
            if(child.getName().equals(name)){
                return child;
            }
        }
        return null;
    }

}
