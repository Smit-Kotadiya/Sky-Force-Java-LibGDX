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
protected int orientationState;

    protected int engineState;
    protected Dice dice;
    protected boolean[] coffee;
    private boolean[] radio;




    public Player() {

        this.coffee=new boolean[]{false,false,false};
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


        //select the dice
      /*  public int select_dice ( int index){
            if (index < diceValues.size() && index >= 0) {
                return index;
            }
            return -1;
        }*/

        //place the dice on the orientation

    public void place_orientation () {

        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && orientationState==0) {
            System.out.println(DiceSelected_index);
            orientationState=1;
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;
        }
    }





     //place teh dice on the engines
        public void place_engine () {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1  && engineState==0) {
             engineState=1;
                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }
        }

        public void place_coffee (int field) {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && coffee[field] == false) {
                if( field==1){
                    coffee[field]=true;
                } else if (field==2) {
                    coffee[field]=true;

                } else if (field==3) {
                    coffee[field]=true;

                }
                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }
            return;
            }


            public void useCoffee(int field) {
                if (coffee[field] == true) {
                    coffee[field] = false;
                }
            }


    public void RerollState(ArrayList<Integer> indices) {
        for (int index : indices) {
            if (index >= 0 && index < RerollState.size()) {
                RerollState.set(index, !RerollState.get(index)); // Toggle the flag for each die
            }

        }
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



    }






















