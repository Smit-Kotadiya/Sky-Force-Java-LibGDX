package com.quantumcraft.skyteam;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import java.util.ArrayList;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch spriteBatch;
    public Texture newboard1;
    public Texture strip_1;
    public Texture strip_2;
    public Texture cup;
    public Texture plane;
    public Texture general;
    public Texture diceOne;
    public Texture diceTwo;
    public Texture diceThree;
    public Texture diceFour;
    public Texture diceFive;
    public Texture diceSix;
    private Texture[] diceTextures;
    Sprite dice1sprite;
    Sprite dice2sprite;
    Sprite dice3sprite;
    Sprite dice4sprite;
    Sprite dice5sprite;
    Sprite dice6sprite;
    Sprite plane2sprite;
    Sprite cupsprite;
    Sprite strip1sprite;
    Sprite strip2sprite;

    public FitViewport viewport;
    public Sprite boardSprite;
    public OrthographicCamera camera;  // Camera for movement
    Vector2 touchPos;
    private final float scrollSpeed = 15f;
    boolean isTouchHandled = false;

    // Camera boundaries
    private final float maxCameraX = 9f; // Right limit of camera
    private final float maxCameraY = 11f; // Top limit of camera
    private final float minCameraX = 2f;  // Left limit of camera
    private final float minCameraY = 4f;

    Player player;
Pilot pilot;
    private Stage stage;
    private Skin skin;

    private ArrayList<Integer> currentDiceValues;
    private ArrayList<Rectangle> diceRegions;




    @Override
    public void create() {
        // Load textures
        newboard1 = new Texture("newboard1.png");

        strip_1 = new Texture("strip1.png");
        strip1sprite= new Sprite(strip_1);
        strip1sprite.setSize(1.8f, 7f); // Set the size (world units)
        strip1sprite.setPosition(3.3f, 7.9f);


        strip_2 = new Texture("strip2.png");
        strip2sprite= new Sprite(strip_2);
        strip2sprite.setSize(2.2f, 7f); // Set the size (world units)
        strip2sprite.setPosition(5.7f, 7.8f);



        cup = new Texture("cup.png");
     //   part = new Texture("part.png");
        plane = new Texture("plane.png");



       general=new Texture("general.png");
        diceOne=new Texture("diceOne.png");
        diceTwo=new Texture("diceTwo.png");
        diceThree=new Texture("diceThree.png");
        diceFour=new Texture("diceFour.png");
        diceFive=new Texture("diceFive.png");
        diceSix=new Texture("diceSix.png");

        diceTextures=new Texture[]{ diceOne,diceTwo,diceThree,diceFour,diceFive,diceSix};

        touchPos = new Vector2();

        spriteBatch = new SpriteBatch(); // Create SpriteBatch for rendering
        camera = new OrthographicCamera();  // Create OrthographicCamera
        viewport = new FitViewport(16, 9, camera);  // Set the world size (e.g., 16:9 aspect ratio)
          player = new Player();
          pilot =new Pilot();
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = new Skin(Gdx.files.internal("uiskin.json"));

        currentDiceValues= new ArrayList<>(4);
        diceRegions= new ArrayList<Rectangle>(4);
    }


    public void resize(int width, int height) {
        // Update the viewport size
        viewport.update(width, height,true);
    }


    public void rollDice(){
        currentDiceValues.clear();
        currentDiceValues= pilot.Roll_PilotDices();

        diceRegions.clear();
        for (int i = 0; i < currentDiceValues.size(); i++) {
            float diceX = -4.2f + (i * 1.2f); // Space between dice
            Rectangle diceRegion = new Rectangle(diceX, 5.5f, 1.1f, 1.1f);
            diceRegions.add(diceRegion);
        }
    }



    @Override
    public void render() {
        // organize code into three methods
        input();
        logic();
        draw();
    }

    private void input() {



        float delta = Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            camera.translate(scrollSpeed * delta, 0);  // Move camera to the right

        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            camera.translate(-scrollSpeed * delta, 0);  // Move camera to the left
        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            camera.translate(0, scrollSpeed * delta);  // Move camera upwards
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            camera.translate(0, -scrollSpeed * delta);  // Move camera downwards
        }



        if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {
            rollDice(); // Roll dice and update values
        }

        if (Gdx.input.isTouched() && !isTouchHandled) {
            touchPos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(touchPos); // Convert the units to the world units of the viewport
            // Check if the touch is inside any dice region
            for (int i = 0; i < diceRegions.size(); i++) {
                Rectangle diceRegion = diceRegions.get(i);
                if (diceRegion.contains(touchPos.x, touchPos.y)) {
                    // Handle dice selection
                    pilot.Select_PilotDices(i);
                    System.out.println("Selected dice: " + currentDiceValues.get(i));
                    System.out.println("selcted_pilotdice_index"+pilot.getSelectedDice());
                    System.out.println("dice values in pilot" + pilot.getDiceValues());

                    // Set flag to prevent further touch handling
                    isTouchHandled = true;
              }
            }
        }

        // Reset touch handled flag when touch is released
        if (!Gdx.input.isTouched()) {
            isTouchHandled = false;
        }

    }














    public void drawDice() {
        for (int i = 0; i < currentDiceValues.size(); i++) {
            int diceValue = currentDiceValues.get(i); // Get dice value (1 to 6)
            spriteBatch.draw(
                diceTextures[diceValue - 1], // Get the correct texture (1-based index)
                -4.2f + i * 1.2f,           // X position (space between dice)
                5.5f,                        // Y position
                1.1f,                        // Width
                1.1f                         // Height
            );
        }
    }




    private void logic() {

    }


    private void draw() {


        camera.zoom = 1.0f;
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        camera.position.x = Math.max(minCameraX, Math.min(maxCameraX, camera.position.x));
        camera.position.y = Math.max(minCameraY, Math.min(maxCameraY, camera.position.y));



        camera.update();
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();

        strip1sprite.draw(spriteBatch);
        strip2sprite.draw(spriteBatch);
        spriteBatch.draw(newboard1,2f,0f,7f,9f);


      spriteBatch.draw(general, -4.2f, 5.5f, 1.1f, 1.1f);
        spriteBatch.draw(general, -3f, 5.5f, 1.1f, 1.1f);
        spriteBatch.draw(general, -1.8f, 5.5f, 1.1f, 1.1f);
        spriteBatch.draw(general, -0.6f, 5.5f, 1.1f, 1.1f);

        drawDice();
        spriteBatch.end();

    }




    @Override
    public void dispose() {
        spriteBatch.dispose();
        newboard1.dispose();
        strip_1.dispose();
        strip_2.dispose();
        cup.dispose();
        //part.dispose();
        diceOne.dispose();
        diceTwo.dispose();
        diceThree.dispose();
        diceFour.dispose();
        diceFive.dispose();
        diceSix.dispose();
        stage.dispose();
        skin.dispose();
    }
}
















/*
//  ui



private void addRollDiceButton() {
    Table table = new Table();
    table.top().pad(10);
    table.setFillParent(true);

    // Create Roll Dice Button
    TextButton rollDiceButton = new TextButton("Roll Dice", skin);
    rollDiceButton.setSize(200f, 80f); // Set the button size explicitly
    rollDiceButton.setPosition(4f, 3f); // Set the button position in world coordinates
    rollDiceButton.addListener(new ClickListener() {
        @Override
        public void clicked(InputEvent event, float x, float y) {
            rollDice(); // Roll dice and update UI
        }
    });
    stage.addActor(rollDiceButton);
}


public void rollDice() {
    // Initialize or clear the dice values
    if (currentDiceValues == null) {
        currentDiceValues = new ArrayList<>();
    } else {
        currentDiceValues.clear();
    }

    // Roll the dice using the Pilot class (update currentDiceValues)
    currentDiceValues = pilot.Roll_PilotDices();
    System.out.println("Rolled dice: " + currentDiceValues);

    // Update the UI to show the dice selection UI (e.g., buttons for each dice)
    addDiceSelectionUI();
}


private void addDiceSelectionUI() {
    stage.clear(); // Clear the stage to remove old UI elements

    // Add the "Roll Dice" button back
    addRollDiceButton();

    // Add dice buttons
    Table diceTable = new Table();
    diceTable.bottom().pad(20); // Position dice at the bottom of the screen
    diceTable.setFillParent(true);

    for (int i = 0; i < currentDiceValues.size(); i++) {
        final int diceIndex = i; // Keep track of the dice index
        int diceValue = currentDiceValues.get(i); // Get the rolled value
        Texture diceTexture = diceTextures[diceValue - 1]; // Map value to texture

        ImageButton diceButton = new ImageButton(new TextureRegionDrawable(new TextureRegion(diceTexture)));
        diceButton.setSize(100f, 100f); // Set the dice button size (100x100 units)
        diceButton.setPosition(2f + i * 1.2f, 2f); // Set the position of the dice buttons in world coordinates

        diceButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                pilot.Select_PilotDices(currentDiceValues.get(diceIndex)); // Call Pilot's selectDice
                System.out.println("Selected dice: " + currentDiceValues.get(diceIndex));
            }
        });

        diceTable.add(diceButton).size(100, 100).pad(10); // Add the dice button to the table with specific size
    }

    stage.addActor(diceTable);
}
*/
