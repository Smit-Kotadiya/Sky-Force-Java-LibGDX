package com.quantumcraft.skyteam;

public class Radio {
    private Field[] fields;
private Airport airport;
    Radio(Airport airport)
    {
        this.airport= airport;
        this.fields = new Field[3];
        initializeFields();
    }

    private void initializeFields()
    {
        fields[0] = new Field(1 , 6 , null, true);
        fields[1] = new Field(1 , 6 , null, false);
        fields[2] = new Field(1 , 6 , null, false);

    }

    /*Checks if the diceValue is suitable for the field*/
    public boolean placeDice(int fieldIndex, int diceValue, boolean playerRole/*, ApproachTrack nearestPlane*/)
    {
        if(fieldIndex < 0 || fieldIndex > fields.length){ return false; }
        System.out.println("place in radio class");
        Field field = fields[fieldIndex];

        if(field.isOccupied() /*&& field.canPlaceDice(diceValue, playerRole)*/)
        {
            System.out.println("set field");
            field.setFieldDiceValue(diceValue);
           // nearestPlane.removePlane();
            airport.setapproach(diceValue);
            return true;
        }
        else
        {
            return false;
        }
    }



    public Field[] getFields() { return fields; }

    /*Checks if there is another dices*/
    public boolean isOccupied(int i)
    {
        return fields[i].isOccupied();
    }

    /*
    public void unsetRadio()
    {
        for(int i=0; i<3; i++)
        {
            fields[i].unsetFieldDiceValue();
        }
    }
     */

    /*Removes the dice after each round*/
    public void resetRound()
    {
        fields[0] = new Field(1 , 6 , null, true);
        fields[1] = new Field(1 , 6 , null, false);
        fields[2] = new Field(1 , 6 , null, false);
    }


}
