package com.quantumcraft.skyteam;

public class Flaps {
    private int currentPosition; // postion of flaps-piece
    private Field[] fields;

    public Flaps() {
        this.currentPosition = 9;
        this.fields = new Field[4];
        initializeFields();
    }

    private void initializeFields() {
        fields[0] = new Field(1, 2, new Switch(), false);
        fields[1] = new Field(2, 3, new Switch(), false);
        fields[2] = new Field(4, 5, new Switch(), false);
        fields[3] = new Field(5, 6, new Switch(), false);
    }

    public boolean placeDice(int fieldIndex, int diceValue, Boolean playerRole) { //checks if dice is allowed to be placed
        if (fieldIndex < 0 || fieldIndex >= fields.length) return false;
        System.out.println("in flaps called");
        Field field = fields[fieldIndex];

        if (!field.isSwitchActive() /*&& field.canPlaceDice(diceValue, playerRole)*/) {
            System.out.println("move part");
            field.activateSwitch();
            field.setFieldDiceValue(diceValue);
            movePart();
            return true;
        }

        return false;
    }

    private void movePart(){ if (currentPosition < 14) currentPosition++; } //increases value of current postion

    public int getCurrentPosition(){ return currentPosition; }

    public Field[] getFields(){ return fields; }

    public Field getAField(int index){ return fields[index]; }

}
