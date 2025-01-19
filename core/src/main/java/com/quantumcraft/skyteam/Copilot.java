package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;
import com.quantumcraft.skyteam.Player;

import java.util.ArrayList;
import java.util.Arrays;

public class Copilot extends Player {
    protected boolean[] flaps;
    protected boolean[] rocketState;

    public Copilot() {
        super();
        this.role = false;
        this.diceValues = new ArrayList<>();
        this.placedDice = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.DiceSelected_index = -1;
        this.RerollState = new ArrayList<>(Arrays.asList(false, false, false, false));
        this.orientationState = 0;
        this.engineState = 0;
        flaps = new boolean[]{false, false, false, false};
        rocketState = new boolean[]{false, false};
        this.rollState = false;
    }

// the functions specific to the copilot fields

    public void makeCoPilotValues() {
        if (this.rollState == false) {
            this.diceValues.clear();
            for (int i = 0; i < 4; i++) {
                this.diceValues.add(dice.rolldice());
            }
            this.rollState = true;
        }
    }

    public void Select_CopilotDices(int index) {
        if (index < this.diceValues.size() && index >= 0) {
            this.DiceSelected_index = index;
        }
        System.out.println("Co-Pilot selected dice index: " + this.DiceSelected_index);
    }


    public void place_flaps(int field) {
        if (placedDice.get(DiceSelected_index) == false && this.DiceSelected_index != -1 && flaps[field] == false) {

            if (field == 0) {
            if (this.diceValues.get(this.DiceSelected_index) == 1 || this.diceValues.get(this.DiceSelected_index) == 2) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {
                    System.out.println("wrong input");
                }
            } else if (field == 1 && flaps[field-1]==true) {
                if ((this.diceValues.get(this.DiceSelected_index) == 2) || (this.diceValues.get(this.DiceSelected_index) == 3)) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {
                    System.out.println("mistake");
                }
            } else if (field == 2 && flaps[field - 1] == true) {
                if (this.diceValues.get(this.DiceSelected_index) == 4 || this.diceValues.get(this.DiceSelected_index) == 5) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {
                    System.out.println("mistake");
                }

            } else if ( field == 3 && flaps[field - 1] == true) {
                if ((this.diceValues.get(this.DiceSelected_index) == 5) || (this.diceValues.get(this.DiceSelected_index) == 6)) {

                    flaps[field] = true;
                    this.placedDice.set(this.DiceSelected_index, true);
                    this.DiceSelected_index = -1;
                } else {
                    System.out.println("mistake");
                }

            }


        }

    }

    public void place_rocket(int field) {
        if (placedDice.get(DiceSelected_index) == false && DiceSelected_index != -1 && rocketState[field] == false) {

            rocketState[field] = true;
            placedDice.set(DiceSelected_index, true);
            DiceSelected_index = -1;
        }
    }

    public void copilotPlacesCoffee(int field) {
        System.out.println("Pilot is placing coffee on field: " + field);
        place_coffee(field); // Call the inherited method from Player
    }



    public void resetAll() {
        super.resetAll(); // Call the Player's reset logic

        rocketState = new boolean[]{false, false};

    }


}


