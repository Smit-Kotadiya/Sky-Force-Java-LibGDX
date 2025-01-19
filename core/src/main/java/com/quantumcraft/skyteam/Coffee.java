package com.quantumcraft.skyteam;
import java.util.Arrays;

public class Coffee {
    private boolean[] coffeeSlots; // coffee-slot enabled/disabled
    private Field[] fields; // dice-fields for coffee

    public Coffee(){
        this.coffeeSlots = new boolean[3];
        this.fields = new Field[3];
        initializeSlots();
        initializeFields();
    }

    private void initializeSlots(){
        coffeeSlots[0] = false;
        coffeeSlots[1] = false;
        coffeeSlots[2] = false;
    }

    private void initializeFields(){
        fields[0] = new Field(1, 6, null, null);
        fields[1] = new Field(1, 6, null, null);
        fields[2] = new Field(1, 6, null, null);
    }

    public boolean placeDiceOnField(int fieldIndex, int diceValue) { // checks if dice is allowed to be placed
        if (fieldIndex < 0 || fieldIndex >= fields.length) return false;
        System.out.println("place dice in coffee");
        Field field = fields[fieldIndex];

      //  if (field.canPlaceDice(diceValue, null)) {
            System.out.println("activate slots in can place");
            activateCoffee();
            field.setFieldDiceValue(diceValue);
            return true;
        //}
        //return false;
    }

    public boolean activateCoffee(){    // enables one more coffes-slot
        for(int i = 0; i < coffeeSlots.length; i++){
            if(!coffeeSlots[i]){
                coffeeSlots[i] = true;
                System.out.println("activated");
                return true;
            }
        }
        return false;
    }

    public void useCoffee(int diceValue, boolean increase){ //enabled coffee-slot is use and diabled afterwarts
        if((diceValue == 1 && !increase) || (diceValue == 6 && increase)) {
            return;
        }
        System.out.println("usecoffee in coffee");
        System.out.println("dice value in coffee" + diceValue);
        System.out.println(increase);
        if (coffeeSlots[0] || coffeeSlots[1] || coffeeSlots[2]) {
            for (int i = 2; i >= 0; i--) {
                if (coffeeSlots[i]) {
                    coffeeSlots[i] = false;
                    break;
                }
            }
        }
    }

    public boolean hasActiveCoffeeSlot() { //checks of coffee is available
        for (boolean slot : coffeeSlots) {
            if (slot) {
                return true;
            }
        }
        return false;
    }

    public boolean[] getCoffeeSlotsStatus(){
        return Arrays.copyOf(coffeeSlots, coffeeSlots.length);
    } // returns status of all coffee-slots

    public Field[] getFields(){ return fields; }
}
