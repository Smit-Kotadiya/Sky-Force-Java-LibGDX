package com.quantumcraft.skyteam;

public class Wheels {

    private int currentPosition;
    private Field[] fields;
    private Flaps flaps;

    public Wheels(){
        this.currentPosition = 0;
        this.fields = new Field[3];
        this.flaps = flaps;
        initializeFields();
    }

    private void initializeFields(){
        fields[0] = new Field(1, 2, new Switch(), Role.PILOT);
        fields[1] = new Field(3, 4, new Switch(), Role.PILOT);
        fields[2] = new Field(5, 6, new Switch(), Role.PILOT);
    }

    public boolean placeDice(int fieldIndex, int diceValue, Role playerRole){
        if (fieldIndex < 0 || fieldIndex >= fields.length) return false;

        Field field = fields[fieldIndex];

        if (!field.isSwitchActive() && field.canPlaceDice(diceValue, playerRole)) {
            field.activateSwitch();
            field.setFieldDiceValue(diceValue);
            movePart();
            return true;
        }
        return false;
    }

    private void movePart(){ if(currentPosition < 3 && currentPosition+1 < flaps.getCurrentPosition()) currentPosition++; }

    public int getCurrentPosition(){ return currentPosition; }

    public Field[] getFields(){ return fields; }
}
