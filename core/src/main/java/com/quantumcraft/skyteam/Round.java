package com.quantumcraft.skyteam;

public class Round {
    private int height;
    private boolean currentPlayer;
    private boolean reroll, touchDown;

    /*Round has a height, which player goes first, does it provide a reroll, indicates if we have landed/crash-landed*/
    public Round(int height, boolean currentPlayer, boolean reroll, boolean touchDown)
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
