package com.quantumcraft.skyteam;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;

public class Player{

    protected boolean role;  // + for pilot and vice versa
    protected ArrayList<Integer> diceValues; // Current values of dice
    protected ArrayList<Boolean> placedDice;
    protected int DiceSelected_index ;//
    protected ArrayList<Boolean> RerollState;

    protected int orientationState;// both pilot and co pilot have their own values for orientationState and engineState

    protected int engineState;

    protected Dice dice;

    protected static boolean[] coffee = new boolean[]{false,false,false}; // variable for coffee fields
    protected static boolean coffeestate= false;   //coffee active or not
    protected boolean[] radio;
protected boolean rollState;  //dice rolled or not



    public Player() {

        this.radio=new boolean[]{false,false};
        dice= new Dice();

    }


        public ArrayList<Integer> roll_dice() {
         ArrayList<Integer> values=new ArrayList<>();
          for(int i=0;i<4;i++){
               values.add(dice.rolldice());
          }
          return values;
        }


        //place the dice on the orientation

    public void place_orientation () {

        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && orientationState==0) {
            orientationState=1;
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;
        }
    }





     //place the dice on the engines
        public void place_engine () {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1  && engineState==0) {
             engineState=1;
                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }
        }

        public void place_coffee (int field) {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && this.coffee[field] == false) {
                if( field <3 && field >= 0){
                    this.coffee[field]=true;
                    placedDice.set(DiceSelected_index, true);
                    DiceSelected_index = -1;
                }


            }
            }

// to increase the value of the dice
            public void useCoffeeRise(int index) {
              if (coffeestate && diceValues.get(index)<6) {
                  diceValues.set(index,(diceValues.get(index)+1)); // Reroll the die
                  this.coffeestate=false;
              }
            }


            // to decrease the value of the dice
    public void useCoffeeFall(int index) {
        if (coffeestate && diceValues.get(index)>1) {
            diceValues.set(index,(diceValues.get(index)-1)); // Reroll the die
            this.coffeestate=false;
        }
        }




//arraylist rolling the selected dice by calling the other function
    public void RerollState(ArrayList<Integer> indices) {
        for (int index : indices) {
            if (index >= 0 && index < RerollState.size()) {
                RerollState.set(index, !RerollState.get(index)); // Toggle the flag for each die
            }

        }
        rerollSelectedDice();
    }


    // Reroll the selected dice
    public void rerollSelectedDice() {
        for (int i = 0; i < RerollState.size(); i++) {
            if (RerollState.get(i)) { // If reroll flag is true
                diceValues.set(i, dice.rolldice()); // Reroll the die
               RerollState.set(i, false); // Reset the reroll flag after rerolling
            }
        }
    }


    // Get whether a dice is flagged for reroll
    public boolean isDiceFlaggedForReroll(int index) {
        if (index >= 0 && index < RerollState.size()) {
            return RerollState.get(index);
        }
        return false;
    }


    public ArrayList<Integer> getDiceValues() {
        return diceValues;
    }


    public int getSelectedDice(){
        return this.DiceSelected_index;
    }

    public void resetAll(){    //after every round reset the values
        // Reset players states
        diceValues.clear(); // Clear dice values
        rollState=false;
        orientationState=0;
        engineState=0;
        coffeestate=false;
        for (int i = 0; i < 3; i++) {
       coffee[i]=false;
        }

        for (int i = 0; i < placedDice.size(); i++) {
            placedDice.set(i, false); // Reset placed dice states
        }

        DiceSelected_index = -1; // Reset selected dice index

        if (RerollState != null) {
            for (int i = 0; i < RerollState.size(); i++) {
                RerollState.set(i, false); // Reset reroll states
            }
        }
    }

    }






















