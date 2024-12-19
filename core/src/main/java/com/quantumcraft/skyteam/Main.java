package com.quantumcraft.skyteam;

import com.badlogic.gdx.Game;

public class Main extends Game {

    @Override
    public void create() {
        Controller controller = new Controller();  // The controller handles the game logic

        // Step 2: Create the GameScreen (View)
        setScreen(new GameScreen(controller));  // Set the GameScreen without passing resources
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






