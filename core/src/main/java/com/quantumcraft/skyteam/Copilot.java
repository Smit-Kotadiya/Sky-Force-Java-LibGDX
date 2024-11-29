package com.quantumcraft.skyteam;

import java.util.ArrayList;
import java.util.Arrays;

public class Copilot extends Player {
    // private ArrayList<Boolean> brakes_seq;

    public Copilot(){
        super();
        this.role= false;
        //  this.flaps_seq = new ArrayList<>(Arrays.asList(false,false,false));
    }


    public void place_flaps() {
        if (placedDice.get(DiceSelected_index) == false) {
            // move the dice on the new position already defined draw  texture (x,y,height,breath);
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index=-1;
        }
    }


}
