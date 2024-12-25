package com.quantumcraft.skyteam;

public class Field {
    private int minDiceValue, maxDiceValue;
    private Integer diceValue;
    private Switch fieldSwitch;
    private Boolean role;

    public Field(int minValue, int maxValue, Switch fieldSwitch, Boolean role) {
        this.minDiceValue = minValue;
        this.maxDiceValue = maxValue;
        this.diceValue = null;
        this.fieldSwitch = fieldSwitch;
        this.role = role;
    }

    public boolean canPlaceDice(int diceValue, Boolean playerRole) {
        return diceValue >= minDiceValue && diceValue <= maxDiceValue && playerRole == role && !isOccupied();
    }

    public boolean checkValue(int diceValue) {
        return diceValue >= minDiceValue && diceValue <= maxDiceValue;
    }

    public void activateSwitch(){ this.fieldSwitch.activate(); }

    public int getMinValue(){ return minDiceValue; }

    public int getMaxValue(){ return maxDiceValue; }

    public Switch getSwitch(){ return fieldSwitch; }

    public Boolean getRole(){ return role; }

    public boolean isSwitchActive(){ return this.fieldSwitch.isActive(); }

    public boolean isOccupied(){ return diceValue == null; }

    public int getFieldDiceValue(){ return diceValue;}

    public void setFieldDiceValue(int diceValue){ this.diceValue = diceValue; }

    public void unsetFieldDiceValue(){ diceValue = null; }
}
