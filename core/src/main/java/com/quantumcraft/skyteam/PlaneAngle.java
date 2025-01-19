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
        fields[0] = new Field(1, 6, null, true);
        fields[1] = new Field(1, 6, null, false);
    }


    /*Checks if there is already a dice on the field*/
    public boolean fieldsFilled()
    {
        return !fields[0].isOccupied() && !fields[1].isOccupied();
    }

    /*Checks if the diceValue is allowed on the field*/
    public boolean placeDice(int fieldIndex, int diceValue, boolean playerRole)
    {
        System.out.println("place dice in plane angle class");
        Field field = fields[fieldIndex];

     //   if(field.canPlaceDice(diceValue, playerRole))
       // {
            field.setFieldDiceValue(diceValue);
            if(fieldsFilled())
            {
                System.out.println("field filled");
                calculateAngle(fields[0].getFieldDiceValue(), fields[1].getFieldDiceValue());
            }
            return true;
        //}
        //return false;
    }

    /*calculates angle after both the dices are placed*/

    public void calculateAngle(int p_dice, int cp_dice)
    {
        System.out.println("calculate");
        int diff = p_dice - cp_dice;
        System.out.println("diff is "+diff);
        int angle = diff * 27;

        updateAngle(angle);
    }

    /*Updates Angle*/
    private void updateAngle(int angle)
    {
        currentValue = currentValue + angle;
        System.out.println("curr valu"+currentValue);
    }

    /*checks for a plane crash*/
    public boolean issafeAngle()
    {
        if(-54 <= currentValue && currentValue <= 54)
        {
            return true;
          /*  if(angle.getAngle == 0)
            {
                System.out.println("Plane Angle is Suitable for Landing");
                return true;
            }
            else
            {
                System.out.println("game end");
                //endGame();
            }*/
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

    /* Removes the dice in each round*/
    public void resetRound()
    {
        fields[0] = new Field(1, 6, null, true);
        fields[1] = new Field(1, 6, null, false);
    }


}
