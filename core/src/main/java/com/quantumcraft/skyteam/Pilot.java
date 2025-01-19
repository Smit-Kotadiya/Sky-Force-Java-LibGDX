package com.quantumcraft.skyteam;

import java.util.ArrayList;
import java.util.Arrays;

public class Pilot extends Player {
    // pilot specific places
    protected boolean[] wheelsState;
    protected boolean[] brakesState;

    protected int rocketState;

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
       this.rollState=false;
        wheelsState = new boolean[]{false, false, false};


        brakesState = new boolean[]{false, false, false};


        //this.brakes_seq = new ArrayList<>(Arrays.asList(false,false,false));
    }

// getting values of the pilot dices
    public void makePilotValues() {
       if(this.rollState==false){
           this.diceValues.clear();
        for(int i=0;i<4;i++){
            this.diceValues.add(dice.rolldice());
        }

        this.rollState=true;}
    }


    public void Select_PilotDices(int index) {
        if (index < this.diceValues.size() && index >= 0) {
            this.DiceSelected_index = index;
        }  // Use the inherited select_dice method to update DiceSelected_index for Pilot
        System.out.println("Pilot selected dice index: " + this.DiceSelected_index);
    }



    //place the dice on the wheels (conditions)

    public void place_wheels(int field) {
        if (this.placedDice.get(this.DiceSelected_index) == false && this.DiceSelected_index != -1 && wheelsState[field] == false) {

            if (field == 0 && (this.diceValues.get(this.DiceSelected_index) == 1 || this.diceValues.get(this.DiceSelected_index) == 2))
            {
                wheelsState[0] = true;
                placedDice.set(this.DiceSelected_index, true);
                this.DiceSelected_index = -1;
            }
            else if (field == 1 && (this.diceValues.get(this.DiceSelected_index) == 3 || this.diceValues.get(this.DiceSelected_index) == 4))
            {
            wheelsState[1] = true;
                placedDice.set(this.DiceSelected_index, true);
                this.DiceSelected_index = -1;
            }
            else if (field==2 && (this.diceValues.get(this.DiceSelected_index)==5 || this.diceValues.get(this.DiceSelected_index)==6))
            {
              wheelsState[2] = true;
                placedDice.set(this.DiceSelected_index, true);
                this.DiceSelected_index = -1;
           }


        }
    }


// breaks conditions
    public void place_brakes(int field) {
        if (this.placedDice.get(this.DiceSelected_index) == false && this.DiceSelected_index != -1  && brakesState[field] == false) {

            if (this.diceValues.get(this.DiceSelected_index) == 2)
            {
                if (field == 0 ) {
                    brakesState[field]=true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("wrong input");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 4)
            {
                if (field == 1 && brakesState[field-1] == true) {
                    brakesState[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 6)
            {
                if (field == 2 &&  brakesState[field-1]==true) {
                    brakesState[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;

                } else {System.out.println("mistake");}
            }


        }

    }



    public void place_rocket () {
        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && rocketState==0) {

            rocketState=1;
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;

        }
    }

    public void pilotPlacesCoffee(int field) {
        System.out.println("Pilot is placing coffee on field: " + field);
        place_coffee(field); // Call the inherited method from Player
    }



    @Override
    public void resetAll() {
        super.resetAll(); // Call the Player's reset logic

        rocketState = 0; // resetting the pilot specific variable
    }



}
