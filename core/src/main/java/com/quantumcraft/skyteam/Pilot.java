package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import com.quantumcraft.skyteam.Player;

import java.util.ArrayList;
import java.util.Arrays;

public class Pilot extends Player {
    protected boolean[] wheels;
    protected boolean[] brakes;

    private int rocketState;

    public Pilot() {
        super();
        this.role = true;
        this.diceValues = new ArrayList<>();
        this.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.DiceSelected_index = -1;
        this.RerollState = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.orientationState = 0;
        this.engineState = 0;
        this.rocketState = 0;

        wheels = new boolean[]{false, false, false};


        brakes = new boolean[]{false, false, false};


        //this.brakes_seq = new ArrayList<>(Arrays.asList(false,false,false));
    }


    public ArrayList<Integer> Roll_PilotDices() {
        this.diceValues.clear();
        this.diceValues.addAll(super.roll_dice());
        System.out.println("get the pilot specific values");
        return this.diceValues;
    }


    public void Select_PilotDices(int index) {
        if (index < this.diceValues.size() && index >= 0) {
            this.DiceSelected_index = index;
        }  // Use the inherited select_dice method to update DiceSelected_index for Pilot
        System.out.println("Pilot selected dice index: " + this.DiceSelected_index);
    }

    //place the dice on the wheels

    public void place_wheels(int field) {
        if (this.placedDice.get(this.DiceSelected_index) == false && this.DiceSelected_index != -1 && wheels[field] == false) {

            if (field == 0 && this.diceValues.get(this.DiceSelected_index) == 1 || this.diceValues.get(this.DiceSelected_index) == 2)
            {
                wheels[0] = true;
            }
            else if (field == 1 && this.diceValues.get(this.DiceSelected_index) == 3 || this.diceValues.get(this.DiceSelected_index) == 4)
            {
            wheels[1] = true;
            }
            else if (field==2&&this.diceValues.get(this.DiceSelected_index)==5||this.diceValues.get(this.DiceSelected_index)==5)
            {
              wheels[2] = true;
           }
            placedDice.set(this.DiceSelected_index, true);
            this.DiceSelected_index = -1;

        }
    }



    public void place_brakes(int field) {
        if (this.placedDice.get(this.DiceSelected_index) == false && this.DiceSelected_index != -1) {

            if (this.diceValues.get(this.DiceSelected_index) == 2)
            {
                if (field == 0 && brakes[field] == false) {
                    brakes[0]=true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("wrong input");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 4)
            {
                if (field == 1 && brakes[field] == false && brakes[field-1] == true) {
                    brakes[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 6)
            {
                if (field == 2 && brakes[field] == false && brakes[field-1]==true) {
                    brakes[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}

            }


        }

    }



    public void place_rocket (int field) {
        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && rocketState==0) {

            rocketState=1;
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;

        }
    }



    public ArrayList<Integer> getDiceValues() {
        return this.diceValues;
    }

    public int getSelectedDice(){
        return this.DiceSelected_index;
    }


}
