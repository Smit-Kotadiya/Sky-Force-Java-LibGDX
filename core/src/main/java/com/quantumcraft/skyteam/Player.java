package com.quantumcraft.skyteam;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Arrays;

public class Player {

    protected boolean role;  // + for pilot and vice versa
    protected ArrayList<Integer> diceValues; // Current values of dice
    protected ArrayList<Boolean> placedDice;
    protected int DiceSelected_index ;//
    protected ArrayList<Boolean> RerollState;

    protected Dice dice;
    protected ArrayList<Vector2> Pilot_PossiblePositions;// possible position where pilot kann place dice

    protected ArrayList<Vector2>CoPilot_PossiblePositions;// possible position where copilot can place dice

    private ArrayList<Vector2>Coffee_PossiblePositions;// possible position where copilot can place dice
    private boolean[] coffee;

    private ArrayList<Vector2>Radio_PossiblePositions;// possible position where copilot can place dice
    private boolean[] radio;




    public Player() {


        this.coffee=new boolean[]{false,false,false};
        this.Coffee_PossiblePositions= new ArrayList<>();
       Coffee_PossiblePositions.add(new Vector2(343f,32f));
       Coffee_PossiblePositions.add(new Vector2(343f,32f));
       Coffee_PossiblePositions.add(new Vector2(343f,32f));


        this.radio=new boolean[]{false,false};
        this.Radio_PossiblePositions= new ArrayList<>();
        Radio_PossiblePositions.add(new Vector2(343f,32f));
        Radio_PossiblePositions.add(new Vector2(343f,32f));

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
        public void select_dice ( int index){
            if (index < diceValues.size() && index >= 0) {
                DiceSelected_index = index;
            }
        }

        //place the dice on the orientation
        public void place_orientation () {

        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {

            //
                if(role) {
                    Vector2 position = Pilot_PossiblePositions.get(0);
               dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
           }
           else{
                    Vector2 position = CoPilot_PossiblePositions.get(0);

               dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                }

                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }
        }


        //place teh dice on the engines
        public void place_engine () {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {

                if (role) {
                    Vector2 position = Pilot_PossiblePositions.get(1);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);//pass the index and  new postions of the dice
                } else {
                    Vector2 position = CoPilot_PossiblePositions.get(1);

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                }
                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }
        }

        public void place_coffee (int index) {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {
                Vector2 position = Coffee_PossiblePositions.get(index);
                if (role) {
                    if (index == 0 && coffee[index] == false) {
                        dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                        coffee[index] = true;
                    } else if (index == 1 && coffee[index] == false) {
                        dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                        coffee[index] = true;
                    } else if (index == 2 && coffee[index] == false) {
                        dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                        coffee[index] = true;
                    }

                } else {

                    if (index == 0 && coffee[index] == false) {
                        dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                        coffee[index] = true;
                    } else if (index == 1 && coffee[index] == false) {
                        dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                        coffee[index] = true;
                    } else if (index == 2 && coffee[index] == false) {
                        dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                        coffee[index] = true;
                    }
                }
                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }


            }


        public void place_rocket (int index) {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {

                if (role && index==-1) {
                    Vector2 position = Pilot_PossiblePositions.get(2);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);//pass the index and  new postions of the dice
                }

                if(!role){
                 if(index==0 && radio[index]==false){
                    Vector2 position = Radio_PossiblePositions.get(index);
                 dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                 radio[index]=true;
                }else if(index==1&& radio[index]==false){
                     Vector2 position = Radio_PossiblePositions.get(index);
                     dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                     radio[index]=true;
                 }
                }

                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;

            }

        }

    public ArrayList<Integer> getDiceValues() {
        return diceValues;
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

    }






















