package com.quantumcraft.skyteam;

import com.badlogic.gdx.Game;

public class Main extends Game {

    @Override
    public void create() {
        Controller controller = new Controller();
        System.out.println("Controller initialized.");
        setScreen(new GameScreen(controller));
        System.out.println("GameScreen set as the active screen.");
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






