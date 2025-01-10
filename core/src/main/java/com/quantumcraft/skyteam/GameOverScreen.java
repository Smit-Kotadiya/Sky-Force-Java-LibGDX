package com.quantumcraft.skyteam;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameOverScreen implements Screen {
    private Controller controller; // Reference to the main game instance
    private Game game; // Reference to the main game instance
    private SpriteBatch spriteBatch;
    private Texture gameOver;
    private Texture quitgame;
    private Texture tryagain;
    private Rectangle quitbutregion;
    private  Rectangle tryagainbutregion;
    private Vector2 touchPos;
FitViewport viewport;
OrthographicCamera camera;


    public GameOverScreen(Game game) {
        this.game = game;
       // Your "Game Over" image
    }

    @Override
    public void show() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(16, 9, camera);
        spriteBatch = new SpriteBatch();
        gameOver = new Texture("gameover.jpg");
        tryagain=new Texture("tryagainbut.png");
        quitgame=new Texture("quitbut.png");
        quitbutregion= new Rectangle(8.2f, 2f, 1.5f, 0.5f);
        tryagainbutregion= new Rectangle(6.3f, 2f, 1.5f, 0.5f);
        touchPos= new Vector2();
        // Initialize any resources here if needed
    }

    @Override
    public void render(float delta) {


        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();
        spriteBatch.draw(gameOver, 0f, 0f, 16f, 9f); // Adjust position and size
        spriteBatch.draw(tryagain, 6.3f, 2f, 1.5f, 0.5f); // Adjust position and size
        spriteBatch.draw(quitgame, 8.2f, 2f, 1.5f, 0.5f); // Adjust position and size

        spriteBatch.end();

        if (Gdx.input.justTouched()) {
            System.out.println("working touch");
            touchPos.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(touchPos);

            if(quitbutregion.contains(touchPos.x,touchPos.y)){
                System.out.println("quit button");
                Gdx.app.exit();
            }

            if(tryagainbutregion.contains(touchPos.x,touchPos.y)){
                System.out.println("quit button");
                game.setScreen(new StartScreen(game));
            }

        }

    }

    @Override
    public void resize(int width, int height) {
        // Handle screen resizing if necessary
        viewport.update(width, height, true);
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
        gameOver.dispose();
        quitgame.dispose();
        tryagain.dispose();
    }
}
