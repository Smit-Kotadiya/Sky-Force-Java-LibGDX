package com.quantumcraft.skyteam;

import com.sun.nio.sctp.SctpSocketOption;

import javax.sound.midi.Soundbank;

public class Engine {
    private Field[] fields;
    private Wheels wheels;
    private Flaps flaps;
    private Breaks breaks;
    private int Speed;
    private boolean Win;

    public Engine(Wheels wheels, Flaps flaps, Breaks breaks){
        this.fields = new Field[2];
        this.wheels = wheels;
        this.flaps = flaps;
        this.breaks = breaks; //if(Value < wheels_piece) Speed = 0; return true;
        initialize();
    }

    private void initialize(){
        fields[0] = new Field(1, 6, null, true);
        fields[1] = new Field(1, 6, null, false);
    }

    private boolean fieldsFilled(){
        return fields[0].isOccupied() && fields[1].isOccupied();
    }

    public boolean placeDice(int fieldIndex, int diceValue, Boolean playerRole){
        System.out.println("engine in engine");
        Field field = fields[fieldIndex];
       //if(field.canPlaceDice(diceValue, playerRole)){
        System.out.println(fieldsFilled());
            field.setFieldDiceValue(diceValue);
        System.out.println(fields[fieldIndex].isOccupied());

            if(!fields[0].isOccupied() && !fields[1].isOccupied()){
                System.out.println("speed calculate");
                Win = calculateSpeed();
            }
            return true;
       // }
        //return false;
    }

    private boolean calculateSpeed(){
        int Value = fields[0].getFieldDiceValue() + fields[1].getFieldDiceValue();
        System.out.println("vlaue addd "+Value);
        int wheels_piece = wheels.getCurrentPosition();
        int flaps_piece = flaps.getCurrentPosition();
        int breaks_piece = breaks.getCurrentPosition();
        System.out.println("flaps pos"+ flaps_piece);
        System.out.println("wheels pos"+ wheels_piece);

       /* if(isLastRound()){
            if(Value < breaks_piece) return true;
            return false;
        }*/
        if(Value < wheels_piece){ Speed = 0; return true; }
        if(Value < flaps_piece){ Speed = 1; return true; }
        if(Value >= flaps_piece){ Speed = 2; return true; }
        return false;
    }

    public Field[] getFields(){ return fields; }

    public int getSpeed(){ return Speed; }

    public boolean getWin(){ return Win; }

    public void resetRound(){
        fields[0] = new Field(1, 6, null, true);
        fields[1] = new Field(1, 6, null, false);
    }

}
