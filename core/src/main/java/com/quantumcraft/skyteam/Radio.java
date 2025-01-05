package com.quantumcraft.skyteam;

public class Radio {
    private Field[] fields;

    Radio()
    {
        fields = new Field[3];
        initializeFields();
    }

    private void initializeFields()
    {
        fields[0] = new Field(1 , 6 , null, PILOT);
        fields[1] = new Field(1 , 6 , null, COPILOT);
        fields[2] = new Field(1 , 6 , null, COPILOT);

    }

    public boolean placeDice(int fieldIndex, int diceValue, Role playerRole, ApproachTrack nearestPlane)
    {
        if(fieldIndex < 0 || fieldIndex > fields.length){ return false; }

        Field field = fields[fieldIndex];

        if(field.isOccupied() && field.canPlaceDice(diceValue, playerRole))
        {
            field.setFieldDiceValue(diceValue);
            nearestPlane.removePlane();
            return true;
        }
        else
        {
            return false;
        }
    }



    public Field[] getFields() { return fields; }

    public boolean isOccupied(int i)
    {
        return field[i].isOccupied();
    }

    public void unsetRadio()
    {
        for(int i=0; i<3; i++)
        {
            fields[i].unsetFieldDiceValue();
        }
    }



}
