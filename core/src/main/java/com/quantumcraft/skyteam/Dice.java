package com.quantumcraft.skyteam;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Random;

public class Dice {

    private int value;
    private Random random;
    public Dice() {
this.random= new Random();
    }

    public int rolldice() {

        value= random.nextInt(6) + 1;
       return value;
    }

    public int getvalue(){
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
