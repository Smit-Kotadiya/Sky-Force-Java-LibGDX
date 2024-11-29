package com.quantumcraft.skyteam;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Arrays;

public class Player {

    protected boolean role;  // + for pilot and vice versa
    protected ArrayList<Integer> diceValues; // Current values of dice
    protected ArrayList<Boolean> placedDice;
    protected int DiceSelected_index=-1 ;//
    protected Dice dice;
    private ArrayList<Vector2> Pilot_PossiblePositions;// possible position where pilot kann place dice
    private ArrayList<Vector2>CoPilot_PossiblePositions;// possible position where copilot can place dice




    public Player() {

        this.diceValues = new ArrayList<>(4);
        this.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.Pilot_PossiblePositions=new ArrayList<>();
        Pilot_PossiblePositions.add(new Vector2(32f,32f)); // can be considered as position of placing dice for ORIENTATION by pilot
        Pilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ENGINE by pilot
        Pilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for COFFEE by pilot(need two more)
        Pilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ROCKET by pilot


        this.CoPilot_PossiblePositions=new ArrayList<>();
        CoPilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ORIENTATION by copilot
        CoPilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ENGINE by copilot
        CoPilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for COFFEE by copilot(need two more)
        CoPilot_PossiblePositions.add(new Vector2(32f,32f)); // can be considered as position of placing dice for ROCKET by copilot(need one more)
dice= new Dice();
    }

        public void roll_dice() {
          diceValues=dice.rolldice();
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

        public void place_coffee () {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {

                if (role) {
                    Vector2 position = Pilot_PossiblePositions.get(2);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);//pass the index and  new postions of the dice
                } else {
                    Vector2 position = CoPilot_PossiblePositions.get(2);

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                }

                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;
            }

        }


        public void place_rocket () {
            if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {

                if (role) {
                    Vector2 position = Pilot_PossiblePositions.get(3);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);//pass the index and  new postions of the dice
                } else {
                    Vector2 position = CoPilot_PossiblePositions.get(3);

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                }
                placedDice.set(DiceSelected_index, true);
                DiceSelected_index = -1;

            }

        }

    }






















