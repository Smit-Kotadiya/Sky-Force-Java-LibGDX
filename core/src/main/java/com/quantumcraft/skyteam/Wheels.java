package com.quantumcraft.skyteam;

public class Wheels {

    private int currentPosition; // postion of the wheels-piece
    private Field[] fields;
    private Flaps flaps;    //needed flap-piece position for colition-testing

    public Wheels(){
        this.currentPosition = 5;
        this.fields = new Field[3];
        this.flaps = flaps;
        initializeFields();
    }

    private void initializeFields(){
        fields[0] = new Field(1, 2, new Switch(), true);
        fields[1] = new Field(3, 4, new Switch(), true);
        fields[2] = new Field(5, 6, new Switch(), true);
    }

    public boolean placeDice(int fieldIndex, int diceValue, Boolean playerRole){  // checks if dice is allowed to be placed
        if (fieldIndex < 0 || fieldIndex >= fields.length) return false;
        System.out.println("succesfullyrun wheels");
        System.out.println(fieldIndex);
        System.out.println(diceValue);
        System.out.println(playerRole);
        Field field = fields[fieldIndex];

        if (field.isSwitchActive()==false /*&& field.canPlaceDice(diceValue, playerRole)*/) {
            System.out.println("activate switch");

            field.activateSwitch();
            System.out.println(field.isSwitchActive());
            field.setFieldDiceValue(diceValue);
            movePart();
            return true;
        }
        return false;
    }

    private void movePart(){ if(currentPosition < 9 /*&& currentPosition+1 < flaps.getCurrentPosition()*/){ // increases current position of the wheel-piece
        System.out.println("movepart");
        currentPosition++;}
    }

    public int getCurrentPosition(){ return currentPosition; }

    public Field[] getFields(){ return fields; }
    public Field getAField(int index){ return fields[index]; }

}
