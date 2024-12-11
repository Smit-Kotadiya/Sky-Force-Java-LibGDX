package com.quantumcraft.skyteam;

public class Switch {
    private boolean active;

    public Switch() {
        this.active = false;
    }

    public void activate(){ this.active = true; }

    public boolean isActive(){ return active; }
}
