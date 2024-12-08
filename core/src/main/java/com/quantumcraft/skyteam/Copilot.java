package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Arrays;

public class Copilot extends Player {
     protected boolean[] flaps;
protected ArrayList<Vector2> Flaps_PossiblePositions;
    public Copilot(){
        super();
        this.role= false;
        this.diceValues=new ArrayList<>();
        this.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.DiceSelected_index=-1 ;
        this.RerollState =new ArrayList<>(Arrays.asList(false, false, false, false));

        this.CoPilot_PossiblePositions=new ArrayList<>();
        CoPilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ORIENTATION by copilot
        CoPilot_PossiblePositions.add(new Vector2(32f,32f));// can be considered as position of placing dice for ENGINE by copilot

         flaps = new boolean[]{false,false,false,false};
         Flaps_PossiblePositions= new ArrayList<>();
         Flaps_PossiblePositions.add(new Vector2(32f,312f));
        Flaps_PossiblePositions.add(new Vector2(32f,312f));
        Flaps_PossiblePositions.add(new Vector2(32f,312f));
        Flaps_PossiblePositions.add(new Vector2(32f,312f));

    }


    public void Roll_CoPilotDices() {
        diceValues.clear();
        diceValues.addAll(super.roll_dice());
        System.out.println("get the copilot specific values");
    }

    public void Select_CoPilotDices(int index) {
        super.select_dice(index);  // Use the inherited select_dice method to update DiceSelected_index for Pilot
        System.out.println("Pilot selected dice index: " + DiceSelected_index);
    }



    public void place_flaps(int index) {
        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1) {
            Vector2 position = Flaps_PossiblePositions.get(index);

            if (diceValues.get(DiceSelected_index) == 1 || diceValues.get(DiceSelected_index) == 2)
            {
                if (index == 0 && flaps[index] == false) {

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    flaps[index] = true;
                    placedDice.set(DiceSelected_index, true);
                    DiceSelected_index = -1;
                } else {System.out.println("wrong input");}
            }

            else if ( diceValues.get(DiceSelected_index) == 2 || diceValues.get(DiceSelected_index) == 3)
            {
                if (index == 1 && flaps[index] == false && flaps[index-1] == true) {

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    flaps[index] = true;
                    placedDice.set(DiceSelected_index, true);
                    DiceSelected_index = -1;
                } else {System.out.println("mistake");}
            }

            else if (  diceValues.get(DiceSelected_index) == 4 || diceValues.get(DiceSelected_index) == 5)
            {
                if (index == 2 && flaps[index] == false && flaps[index-1]==true) {

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    flaps[index] = true;
                    placedDice.set(DiceSelected_index, true);
                    DiceSelected_index = -1;
                } else {System.out.println("mistake");}

            }

            else if (  diceValues.get(DiceSelected_index) == 5 || diceValues.get(DiceSelected_index) == 6)
            {
                if (index == 3 && flaps[index] == false && flaps[index-1]==true) {

                    dice.setCoPilot_DicePositions(DiceSelected_index, position.x, position.y);
                    flaps[index] = true;
                    placedDice.set(DiceSelected_index, true);
                    DiceSelected_index = -1;
                } else {System.out.println("mistake");}

            }


        }

    }

}


