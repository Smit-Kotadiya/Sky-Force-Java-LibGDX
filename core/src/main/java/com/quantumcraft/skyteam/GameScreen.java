package com.quantumcraft.skyteam;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameScreen implements Screen {
    private SpriteBatch batch;  // Local SpriteBatch
    private FitViewport viewport;  // Local Viewport
Controller controller;
    public GameScreen(Controller controller) {
this.controller= controller;
        batch = new SpriteBatch();
        viewport = new FitViewport(800, 600); // Adjust to your game's world size
    }

    @Override
    public void show() {
        // Called when this screen becomes the current screen
    }

    @Override
    public void render(float delta) {
        // Clear the screen
        com.badlogic.gdx.Gdx.gl.glClearColor(0, 0, 0, 1);
        com.badlogic.gdx.Gdx.gl.glClear(com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT);

        // Apply the viewport and begin drawing
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();
        // Add your drawing code here (e.g., draw textures or sprites)
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        // Update the viewport when the window is resized
        viewport.update(width, height, true);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        // Dispose of the resources specific to this screen
        batch.dispose();  // Dispose of the SpriteBatch
    }
}
