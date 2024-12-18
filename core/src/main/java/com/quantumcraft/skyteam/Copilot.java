package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import com.quantumcraft.skyteam.Player;

import java.util.ArrayList;
import java.util.Arrays;

public class Copilot extends Player {
     protected boolean[] flaps;
protected ArrayList<Vector2> Flaps_PossiblePositions;
    private boolean[] rocketState;

    public Copilot(){
        super();
        this.role= false;
        this.diceValues=new ArrayList<>();
        this.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.DiceSelected_index=-1 ;
        this.RerollState =new ArrayList<>(Arrays.asList(false, false, false, false));
        this.orientationState=0;
      this.engineState=0;
           flaps = new boolean[]{false,false,false,false};
rocketState= new boolean[]{false,false};

    }


    public void Roll_CoPilotDices() {
        this.diceValues.clear();
        this.diceValues.addAll(super.roll_dice());
        System.out.println("get the copilot specific values");
    }

    public void Select_CoPilotDices(int index) {
        this.DiceSelected_index=index;  // Use the inherited select_dice method to update DiceSelected_index for Pilot
        System.out.println("Pilot selected dice index: " + this.DiceSelected_index);
    }








    public void place_flaps(int field) {
        if (placedDice.get(DiceSelected_index) == false && this.DiceSelected_index != -1 && flaps[field]==false) {


            if (this.diceValues.get(this.DiceSelected_index) == 1 || this.diceValues.get(this.DiceSelected_index) == 2)
            {
                if (field == 0 && flaps[field] == false) {
                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("wrong input");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 2 || this.diceValues.get(this.DiceSelected_index) == 3)
            {
                if (field == 1 && flaps[field] == false && flaps[field-1] == true) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}
            }

            else if (  this.diceValues.get(this.DiceSelected_index) == 4 || this.diceValues.get(this.DiceSelected_index) == 5)
            {
                if (field == 2 && flaps[field] == false && flaps[field-1]==true) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}

            }

            else if (  this.diceValues.get(this.DiceSelected_index) == 5 || this.diceValues.get(this.DiceSelected_index) == 6)
            {
                if (field == 3 && flaps[field] == false && flaps[field-1]==true) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}

            }


        }

    }

    public void place_rocket (int field) {
        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && rocketState[field]==false) {

            rocketState[field]=true;
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;
        }
    }

}


