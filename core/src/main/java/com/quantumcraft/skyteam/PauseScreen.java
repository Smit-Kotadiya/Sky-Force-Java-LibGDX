package com.quantumcraft.skyteam;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class PauseScreen implements Screen {
    private Game game; // Reference to the main game instance
    private SpriteBatch spriteBatch;
    FitViewport viewport;
    OrthographicCamera camera;
    private Texture lookaway;
    private Rectangle buttonRegion;
    Vector2 touchPos;
    private GameScreen gamescreen;


    public PauseScreen(Game game, GameScreen gamescreen) {
        this.game= game;
       this.gamescreen=gamescreen;
    }



    @Override
    public void show() {
        camera = new OrthographicCamera();
        spriteBatch = new SpriteBatch();
        lookaway= new Texture("lookaway.jpg");
        buttonRegion= new Rectangle(6.2f, 2f, 3.7f, 2f);
        touchPos= new Vector2();
        viewport = new FitViewport(16, 9, camera);  // Set the world size (e.g., 16:9 aspect ratio)

    }



    @Override
    public void resize(int width, int height) {
        // Handle screen resizing if necessary
        viewport.update(width, height, true);
    }

    @Override
    public void render(float delta) {
        input();
        draw();
    }


    public void input() {

        if (Gdx.input.justTouched()) {
            System.out.println("working touch");
            touchPos.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(touchPos);

            if (buttonRegion.contains(touchPos.x, touchPos.y)) {
                System.out.println("region not selected works");
                game.setScreen(gamescreen);
            }
        }
    }

    public void draw(){

        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();
        spriteBatch.draw(lookaway, 0f, 0f, 16f, 9f); // Adjust position and size

        spriteBatch.end();


    }


    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
        // Dispose of resources when the screen is hidden
    }

    @Override
    public void dispose() {
        spriteBatch.dispose();
        lookaway.dispose();
    }







}


