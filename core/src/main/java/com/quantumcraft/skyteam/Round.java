package com.quantumcraft.skyteam;

public class Round {
    private int height;
    private boolean currentPlayer;
    private boolean reroll, touchDown;

    public void setRound(int height, boolean currentPlayer, boolean reroll, boolean touchDown)
    {
        this.height = height;
        this.currentPlayer = currentPlayer;
        this.reroll = reroll;
        this.touchDown = touchDown;
    }

    public int getHeight()
    {
        return height;
    }

    public boolean getcurrentPlayer(){ return currentPlayer; }

    public boolean getReroll(){ return reroll; }

    public boolean getTouchDown()
    {
        return touchDown;
    }
}
