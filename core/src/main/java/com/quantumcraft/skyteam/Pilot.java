package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import com.quantumcraft.skyteam.Player;

import java.util.ArrayList;
import java.util.Arrays;

public class Pilot extends Player {
     protected boolean[] wheels;
     protected boolean[] brakes;
    private ArrayList<Vector2> Wheels_PossiblePositions;// possible position of wheels can place dice
    private ArrayList<Vector2> Brakes_PossiblePositions;// possible position of brakes can place dice


    public Pilot(){
        super();
        this.role= true;
        this.diceValues=new ArrayList<>();
        this.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.DiceSelected_index=-1 ;
this.RerollState=new ArrayList<>(Arrays.asList(false, false, false, false));
        this.Pilot_PossiblePositions=new ArrayList<>();
        Pilot_PossiblePositions.add(new Vector2(32f,32f)); // can be considered as position of placing dice for ORIENTATION by pilot
        Pilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ENGINE by pilot
        Pilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ROCKET by pilot

        wheels=new boolean[]{false,false,false};
        Wheels_PossiblePositions= new ArrayList<>();
        Wheels_PossiblePositions.add(new Vector2(343f,32f));
        Wheels_PossiblePositions.add(new Vector2(343f,32f));
        Wheels_PossiblePositions.add(new Vector2(343f,32f));


        brakes=new boolean[]{false,false,false};
        Brakes_PossiblePositions= new ArrayList<>();
        Brakes_PossiblePositions.add(new Vector2(22f,32f));
        Brakes_PossiblePositions.add(new Vector2(22f,32f));
        Brakes_PossiblePositions.add(new Vector2(22f,32f));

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
        this.DiceSelected_index= index;
        }  // Use the inherited select_dice method to update DiceSelected_index for Pilot
        System.out.println("Pilot selected dice index: " + this.DiceSelected_index);
    }

    //place the dice on the wheels

    public void place_wheels(int index) {
        if (this.placedDice.get(this.DiceSelected_index) == false  && this.DiceSelected_index != -1)  {

            if (this.diceValues.get(this.DiceSelected_index) == 1 || this.diceValues.get(this.DiceSelected_index) == 2) {
                if (index == 0 && wheels[index] == false) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(this.DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {
                    System.out.println("mistake");
                }
            } else if (this.diceValues.get(this.DiceSelected_index) == 3 || this.diceValues.get(this.DiceSelected_index) == 4) {
                if (index == 1 && wheels[index] == false) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(this.DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {
                    System.out.println("mistake");
                }
            } else if (this.diceValues.get(this.DiceSelected_index) == 5 || this.diceValues.get(this.DiceSelected_index) == 5) {
                if (index == 2 && wheels[index] == false) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(this.DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {
                    System.out.println("mistake");
                }

            }
            placedDice.set(this.DiceSelected_index, true);
            this.DiceSelected_index = -1;

        }
    }



    public void place_brakes(int index) {
        if (this.placedDice.get(this.DiceSelected_index) == false && this.DiceSelected_index != -1) {

            if (this.diceValues.get(this.DiceSelected_index) == 2)
            {
                if (index == 0 && brakes[index] == false) {
                    Vector2 position = Brakes_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(this.DiceSelected_index, position.x, position.y);
                    brakes[index] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("wrong input");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 4)
            {
                if (index == 1 && brakes[index] == false && brakes[index-1] == true) {
                    Vector2 position = Brakes_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(this.DiceSelected_index, position.x, position.y);
                    brakes[index] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}
            }

            else if ( this.diceValues.get(this.DiceSelected_index) == 6)
            {
                if (index == 2 && brakes[index] == false && brakes[index-1]==true) {
                    Vector2 position = Brakes_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(this.DiceSelected_index, position.x, position.y);
                    brakes[index] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {System.out.println("mistake");}

            }


        }

    }


    public ArrayList<Integer> getDiceValues() {
        return this.diceValues;
    }

    public int getSelectedDice(){
        return this.DiceSelected_index;
    }

}
