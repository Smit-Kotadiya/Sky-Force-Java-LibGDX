package com.quantumcraft.skyteam;

public class Switch {       //simple switch statment (on/off <-> true/false) for the Field-Switches on the board
    private boolean active;

    public Switch() {
        this.active = false;
    }

    public void activate(){ this.active = true; }

    public boolean isActive(){ return active; }
}
