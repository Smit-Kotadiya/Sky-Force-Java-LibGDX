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

    public boolean fieldsFilled()
    {
        return !fields[0].isOccupied() && !fields[1].isOccupied();
    }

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


    public void calculateAngle(int p_dice, int cp_dice)
    {
        System.out.println("calculate");
        int diff = p_dice - cp_dice;
        System.out.println("diff is "+diff);
        int angle = diff * 27;

        updateAngle(angle);
    }

    private void updateAngle(int angle)
    {
        currentValue = currentValue + angle;
        System.out.println("curr valu"+currentValue);
    }

    public boolean issafeAngle()
    {
        if(-81 <= currentValue && currentValue <= 81)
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

public void resetRound(){
    fields[0] = new Field(1, 6, null, true);
    fields[1] = new Field(1, 6, null, false);
}


}
