package com.quantumcraft.skyteam;

public class Field {
    private int minDiceValue, maxDiceValue; //allowed dice-value-range
    private Integer diceValue;
    private Switch fieldSwitch; //switch that aktivates if dice is placed on the field
    private Boolean role; //allowed roll that can place a dice on the field (pilot/co-pilot)

    public Field(int minValue, int maxValue, Switch fieldSwitch, Boolean role) {
        this.minDiceValue = minValue;
        this.maxDiceValue = maxValue;
        this.diceValue = null;
        this.fieldSwitch = fieldSwitch;
        this.role = role;
    }

    public boolean canPlaceDice(int diceValue, Boolean playerRole) { //check if dice is allowed to be placed
        return diceValue >= minDiceValue && diceValue <= maxDiceValue && playerRole == role && isOccupied() && !isSwitchActive();
    }

    public boolean checkValue(int diceValue) {
        return diceValue >= minDiceValue && diceValue <= maxDiceValue;
    } //checks if dice-value is in range

    public void activateSwitch(){ this.fieldSwitch.activate(); } //activates field-switch

    public int getMinValue(){ return minDiceValue; }

    public int getMaxValue(){ return maxDiceValue; }

    public Switch getSwitch(){ return fieldSwitch; }

    public Boolean getRole(){ return role; }

    public boolean isSwitchActive(){ return this.fieldSwitch.isActive(); }

    public boolean isOccupied(){ return diceValue == null; } //meaning inverted (isNotOccupied)

    public int getFieldDiceValue(){ return diceValue;} //returns value of the current placed dice

    public void setFieldDiceValue(int diceValue){ this.diceValue = diceValue; }

    public void unsetFieldDiceValue(){ diceValue = null; }
}
