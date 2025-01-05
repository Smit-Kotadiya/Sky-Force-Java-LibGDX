package com.quantumcraft.skyteam;

public class PlaneAngle {
    private int currentValue = 0;
    private Field[] fields;

    public PlaneAngle()
    {
        this.fields = new Field[2];
        initialize();
    }

    private void initialize()
    {
       fields[0] = new Field(1, 6, null, Role.PILOT);
       fields[1] = new Field(1, 6, null, Role.COPILOT);
    }

    public boolean fieldsFilled()
    {
        return fields[0].isOccupied() && fields[1].isOccupied();
    }

    public boolean placeDice(int fieldIndex, int diceValue, Role playerRole)
    {
        Field field = fields[fieldIndex];

        if(field.canPlaceDice(diceValue, playerRole))
        {
            field.setFieldDiceValue(diceValue);
            if(fieldsFilled())
            {
                calculateAngle(fields[0].getFieldDiceValue(), fields[1].getFieldDiceValue());
            }
            return true;
        }
        return false;
    }


    public void calculateAngle(int p_dice, int cp_dice)
    {
        int diff = p_dice - cp_dice;
        int angle = diff * 18;

        updateAngle(int angle);
    }

    private void updateAngle(int angle)
    {
        currentValue = currentValue + angle;
    }

    public boolean issafeAngle()
    {
        if(-30 <= currentValue && currentValue <= 30)
        {
            return true;
            if(angle.getAngle == 0)
            {
                System.out.println("Plane Angle is Suitable for Landing");
                return true;
            }
            else
            {
                endGame();
            }
        }

        else
        {
            return false;
        }
    }

    public int getAngle()
    {
        return currentValue;
    }

    public Field[] getFields() { return fields; }

    public boolean isOccupied(int index)
    {
        return fields[index].isOccupied();
    }




}

