package com.quantumcraft.skyteam;

import com.badlogic.gdx.Game;

public class Main extends Game {

    @Override
    public void create() {
       // Controller controller = new Controller(this);
        //System.out.println("Controller initialized.");
        setScreen(new StartScreen(this)/*  StartScreen(controller) GameScreen(controller)*/);
        System.out.println("StartScreen set as the active screen.");
    }

    @Override
    public void render() {
        super.render();  // Delegate rendering to the current screen
    }

    @Override
    public void dispose() {
        super.dispose();  // Dispose of the current screen's resources
    }
}






