package com.iska.nightcrew.engine;

import com.iska.nightcrew.filesystem.VirtualFolder;

public class Session {
    private VirtualFolder virtualFolder;

    public Session(VirtualFolder virtualFolder){
        this.virtualFolder = virtualFolder;
    }

    public VirtualFolder getVirtualFolder(){
        return virtualFolder;
    }

    public void setVirtualFolder(VirtualFolder virtualFolder){
        this.virtualFolder = virtualFolder;
    }

}

