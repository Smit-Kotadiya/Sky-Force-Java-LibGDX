package com.quantumcraft.skyteam;

import com.sun.nio.sctp.SctpSocketOption;

public class Engine {
    private Field[] fields;
    private Wheels wheels;
    private Flaps flaps;
    private Breaks breaks;
    private int Speed;
    private boolean Win;

    public Engine(){
        this.fields = new Field[2];
        this.wheels = wheels;
        this.flaps = flaps;
        this.breaks = breaks; //if(Value < wheels_piece) Speed = 0; return true;
        initialize();
    }

    private void initialize(){
        fields[0] = new Field(1, 6, null, Role.PILOT);
        fields[1] = new Field(1, 6, null, Role.COPILOT);
    }

    private boolean fieldsFilled(){
        return fields[0].isOccupied() && fields[1].isOccupied();
    }

    public boolean placeDice(int fieldIndex, int diceValue, Role playerRole){
        Field field = fields[fieldIndex];

        if(field.canPlaceDice(diceValue, playerRole)){
            field.setFieldDiceValue(diceValue);
            if(fieldsFilled()) Win = calculateSpeed();
            return true;
        }
        return false;
    }

    private boolean calculateSpeed(){
        int Value = fields[0].getFieldDiceValue() + fields[1].getFieldDiceValue();
        int wheels_piece = wheels.getCurrentPosition();
        int flaps_piece = flaps.getCurrentPosition();
        int breaks_piece = breaks.getCurrentPosition();

       /* if(isLastRound()){
            if(Value < breaks_piece) return true;
            return false;
        }*/
        if(Value < wheels_piece){ Speed = 0; return true; }
        if(Value < flaps_piece){ Speed = 1; return true; }
        if(Value > flaps_piece){ Speed = 2; return true; }
        return false;
    }

    public Field[] getFields(){ return fields; }

    public int getSpeed(){ return Speed; }

    public boolean getWin(){ return Win; }
}
