package com.quantumcraft.skyteam;

public class Field {
    private int minDiceValue, maxDiceValue;
    private Switch fieldSwitch;
    private Role role;

    public Field(int minValue, int maxValue, Switch fieldSwitch, Role role) {
        this.minDiceValue = minValue;
        this.maxDiceValue = maxValue;
        this.fieldSwitch = fieldSwitch;
        this.role = role;
    }

    public boolean canPlaceDice(int diceValue, Role playerRole) {
        return dice.getValue() >= minDiceValue && dice.getValue() <= maxDiceValue && playerRole == role;
    }

    public boolean checkValue(int diceValue) {
        return diceValue >= minDiceValue && diceValue <= maxDiceValue;
    }

    public void activateSwitch(){ this.fieldSwitch.activate(); }

    public int getMinValue(){ return minDiceValue; }

    public int getMaxValue(){ return maxDiceValue; }

    public Switch getSwitch(){ return fieldSwitch; }

    public Role getRole(){ return role; }

    public boolean isSwitchActive(){ return this.fieldSwitch.isActive(); }
}
