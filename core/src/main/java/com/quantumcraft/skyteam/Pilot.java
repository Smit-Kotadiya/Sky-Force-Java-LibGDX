package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import com.quantumcraft.skyteam.Main;
import com.quantumcraft.skyteam.Player;

import java.util.ArrayList;
import java.util.Arrays;

public class Pilot extends Player {
     private boolean[] wheels;
     private boolean[] brakes;
    protected ArrayList<Vector2> Wheels_PossiblePositions;// possible position of wheels can place dice
    protected ArrayList<Vector2> Brakes_PossiblePositions;// possible position of brakes can place dice


    public Pilot(){
        this.role= true;
        this.wheels=new boolean[]{false,false,false};
        this.Wheels_PossiblePositions= new ArrayList<>();
        Wheels_PossiblePositions.add(new Vector2(343f,32f));
        Wheels_PossiblePositions.add(new Vector2(343f,32f));
        Wheels_PossiblePositions.add(new Vector2(343f,32f));


        this.brakes=new boolean[]{false,false,false};
        this.Brakes_PossiblePositions= new ArrayList<>();
        Brakes_PossiblePositions.add(new Vector2(22f,32f));
        Brakes_PossiblePositions.add(new Vector2(22f,32f));
        Brakes_PossiblePositions.add(new Vector2(22f,32f));

        //this.brakes_seq = new ArrayList<>(Arrays.asList(false,false,false));
    }

    //place the dice on the wheels

    public void place_wheels(int index) {
        if (placedDice.get(DiceSelected_index) == false  && DiceSelected_index != -1)  {

            if (diceValues.get(DiceSelected_index) == 1 || diceValues.get(DiceSelected_index) == 2) {
                if (index == 0 && wheels[index] == false) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {
                    System.out.println("mistake");
                }
            } else if (diceValues.get(DiceSelected_index) == 3 || diceValues.get(DiceSelected_index) == 4) {
                if (index == 1 && wheels[index] == false) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {
                    System.out.println("mistake");
                }
            } else if (diceValues.get(DiceSelected_index) == 5 || diceValues.get(DiceSelected_index) == 5) {
                if (index == 2 && wheels[index] == false) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {
                    System.out.println("mistake");
                }

            }
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;

        }
    }



    public void place_brakes(int index) {
        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {

            if (diceValues.get(DiceSelected_index) == 2)
            {
                if (index == 0 && wheels[index] == false) {
                    Vector2 position = Brakes_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    wheels[index] = true;
                } else {System.out.println("wrong input");}
            }

            else if ( diceValues.get(DiceSelected_index) == 4)
            {
                if (index == 1 && brakes[index] == false && brakes[index-1] == true) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    brakes[index] = true;
                } else {System.out.println("mistake");}
            }

            else if ( diceValues.get(DiceSelected_index) == 6)
            {
                if (index == 2 && brakes[index] == false && brakes[index-1]==true) {
                    Vector2 position = Wheels_PossiblePositions.get(index);
                    dice.setPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    brakes[index] = true;
                } else {System.out.println("mistake");}

            }

            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;
        }

    }

}
