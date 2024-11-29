package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;

public class Dice {
    protected ArrayList<Integer> diceValues;  // it stores the values of dices
    protected ArrayList<Vector2> Pilot_DicePositions;
    protected ArrayList<Vector2> CoPilot_DicePositions;

    public Dice() {
        this.diceValues = new ArrayList<>(4);
        this.Pilot_DicePositions = new ArrayList<>(4);
        this.CoPilot_DicePositions=new ArrayList<>(4);

        for (int i = 0; i < 4; i++) {
            Pilot_DicePositions.add(new Vector2(50 + i * 100, 50)); // Example default positions
        }

        for (int i = 0; i < 4; i++) {
            CoPilot_DicePositions.add(new Vector2(50 + i * 100, 50)); // Example default positions
        }

    }


        public ArrayList<Integer> rolldice() {
        diceValues.clear();
        for (int i = 0; i < 4; i++) {
            diceValues.add((int) (Math.random() * 6) + 1);
            System.out.println(diceValues.get(i));

        }
        return diceValues;
    }

    public void setPilot_DicePositions(int index, float x, float y) {
        if (index >= 0 && index < Pilot_DicePositions.size()) {
            Pilot_DicePositions.get(index).set(x, y);
        }
    }

    public Vector2 getPilot_DicePositions(int index) {
        if (index >= 0 && index < Pilot_DicePositions.size()) {
            return Pilot_DicePositions.get(index);  // Return the position of the dice at the specified index
        }
        return null;  // If the index is out of bounds, return null
    }

    public void setCoPilot_DicePositions(int index, float x, float y) {
        if (index >= 0 && index < CoPilot_DicePositions.size()) {
            CoPilot_DicePositions.get(index).set(x, y);
        }
    }

    public Vector2 getCoPilot_DicePositions(int index) {
        if (index >= 0 && index < CoPilot_DicePositions.size()) {
            return CoPilot_DicePositions.get(index);  // Return the position of the dice at the specified index
        }
        return null;  // If the index is out of bounds, return null
    }

}
