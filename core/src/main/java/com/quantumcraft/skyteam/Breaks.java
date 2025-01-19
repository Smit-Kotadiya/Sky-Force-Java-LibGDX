package com.quantumcraft.skyteam;

public class Breaks {

    private int currentPosition = 0; // current position of break-piece
    private Field[] fields; // dice-fields for break

    public Breaks(){
        this.currentPosition = 0;
        this.fields = new Field[3];
        initializeFields();
    }

    private void initializeFields(){
        fields[0] = new Field(2, 2, new Switch(), true);
        fields[1] = new Field(4, 4, new Switch(), true);
        fields[2] = new Field(6, 6, new Switch(), true);
    }

    public boolean placeDice(int fieldIndex, int diceValue, Boolean playerRole) {
        if (fieldIndex < 0 || fieldIndex >= fields.length) return false;

        Field field = fields[fieldIndex];

        if (!field.isSwitchActive() /*&& field.canPlaceDice(diceValue, playerRole)*/) {
            field.activateSwitch();
            field.setFieldDiceValue(diceValue);
            movePart();
            return true;
        }
        return false;
    }

    private void movePart(){ if(currentPosition < 3) currentPosition++; } // increases value of current position

    public int getCurrentPosition(){ return currentPosition; }

    public Field[] getFields(){ return fields; }
    public Field getAField(int index){ return fields[index]; }
}
