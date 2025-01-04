package com.quantumcraft.skyteam;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import org.w3c.dom.css.Rect;

import java.util.ArrayList;
import java.util.Vector;

import static com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable.draw;

public class GameScreen implements Screen {
    Controller controller;
    Player player;
    Pilot pilot;
    Copilot copilot;
    Wheels wheels;
Flaps flaps;
Breaks breaks;
Engine engine;
Coffee coffee;
PlaneAngle planeAngle;
Radio radio;
Airport airport;

    public Texture pilotim;
    public Texture ptag;
    public Texture copilotim;
    public Texture cotag;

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
    public Texture part;
 public Texture mark3;
 public Texture mark2;
 public Texture mark1;
public Texture axis;
    private Texture[] diceTextures;

    //sprites for textures

    Sprite dice1sprite;
    Sprite dice2sprite;
    Sprite dice3sprite;
    Sprite dice4sprite;
    Sprite dice5sprite;
    Sprite dice6sprite;
Sprite axisSprite;
    Sprite strip1sprite;
    Sprite strip2sprite;
    private Sprite[] diceSprite;

     Sprite wheelswitch1;
     Sprite   wheelswitch2;
    Sprite wheelswitch3;
    private Sprite[] wheelsprite;
    private ArrayList<Vector2> wheelswitchposition;
    Sprite mark3sprite;
    private ArrayList<Vector2> mark3positions;

    Sprite flapswitch1;
    Sprite   flapswitch2;
    Sprite flapswitch3;
    Sprite flapswitch4;
private Sprite[] flapsprite;
    private ArrayList<Vector2> flapswitchposition;
Sprite mark2sprite;

    Sprite breakswitch1;
    Sprite breakswitch2;
    Sprite breakswitch3;
    Sprite breakswitch4;
    private Sprite[] breaksprite;
    private ArrayList<Vector2> breakswitchposition;
    Sprite mark1sprite;

    Sprite plane1;
    Sprite plane2;
    Sprite plane3;
    Sprite plane4;
    Sprite plane5;
    Sprite plane6;
    Sprite plane7;
    Sprite plane8;
    Sprite plane9;
private Sprite[] planeSprite;
private ArrayList<Vector2> planepositions;
    FitViewport viewport;
    Sprite boardSprite;
    OrthographicCamera camera;  // Camera for movement
    Vector2 touchPos;
    private final float scrollSpeed = 15f;

    // Camera boundaries
    private final float maxCameraX = 9f; // Right limit of camera
    private final float maxCameraY = 11f; // Top limit of camera
    private final float minCameraX = 2f;  // Left limit of camera
    private final float minCameraY = 4f;

    private ArrayList<Integer> currentDiceValues;
    private ArrayList<Rectangle> pilotDiceRegions;
    private ArrayList<Rectangle>copilotDiceRegions;

    private ArrayList<Rectangle> possiblePilotRegions;
    private ArrayList<Rectangle> possibleCopilotRegions;

    private ArrayList<Rectangle> possibleCoffeeRegions;

    private ArrayList<Vector2> cuppositions;
    Sprite cup1sprite;
    Sprite cup2sprite;
    Sprite cup3sprite;
    private Sprite[] cupsprite;
 private ArrayList<Rectangle> cupRegions;

    private ArrayList<Vector2> pilotDicePositions;
    private ArrayList<Vector2> copilotDicePositions;


    //  turn variable temporary;
    private boolean turn;

    //reroll temporaray
    private boolean replace;
    private boolean incordec;
    private boolean[] cupstate;



    public GameScreen(Controller controller) {

        this.controller = controller;
        viewport = new FitViewport(800, 600); // Adjust to your game's world size


    }


    @Override
    public void show() {
        pilot = new Pilot();
        copilot = new Copilot();
        player = new Player();
        wheels = new Wheels();
        flaps = new Flaps();
        breaks=new Breaks();
        engine= new Engine(wheels,flaps,breaks);
        coffee= new Coffee();
planeAngle= new PlaneAngle();
airport = new Airport();
radio= new Radio(airport);

        controller.setPlayer(this.player);
        controller.setPilot(this.pilot);
        controller.setCopilot(this.copilot);
        controller.setWheels(this.wheels);
       controller.setFlaps(this.flaps);
       controller.setBreaks(this.breaks);
  controller.setEngine(this.engine);
        controller.setCoffee(this.coffee);
        controller.setPlaneAngle(this.planeAngle);
    controller.setAirport(this.airport);
        controller.setRadio(this.radio);

        newboard1 = new Texture("newboard1.png");

        pilotim = new Texture("pilot.png");
        copilotim = new Texture("copilot.png");
        ptag = new Texture("ptag.png");
        cotag = new Texture("cotag.png");
axis= new Texture("axis1.png");
axisSprite= new Sprite(axis);
axisSprite.setPosition(4.46f,5.75f);
axisSprite.setSize(2.1f,1.4f);
axisSprite.setOrigin(axisSprite.getWidth() / 2, axisSprite.getHeight() / 2);
axisSprite.setRotation(0);  // left side 30  55  80     right side minus

        strip_1 = new Texture("strip1.png");
        strip1sprite = new Sprite(strip_1);
        strip1sprite.setSize(1.8f, 7f); // Set the size (world units)
        strip1sprite.setPosition(3.3f, 7.79f); //7.9  6.96


        strip_2 = new Texture("strip2.png");
        strip2sprite = new Sprite(strip_2);
        strip2sprite.setSize(1.81f, 7f); // Set the size (world units)
        strip2sprite.setPosition(5.92f, 7.78f);


        cup = new Texture("cup.png");
        //   part = new Texture("part.png");
        plane = new Texture("plane.png");
        plane1= new Sprite(plane);
        plane2= new Sprite(plane);
        plane3= new Sprite(plane);
        plane4= new Sprite(plane);
        plane5= new Sprite(plane);
        plane6= new Sprite(plane);
        plane7= new Sprite(plane);
        plane8= new Sprite(plane);
        plane9= new Sprite(plane);
     planeSprite= new Sprite[]{plane1,plane2,plane3,plane4,plane5,plane6,plane7,plane8,plane9};
     planepositions=new ArrayList<Vector2>();
     planepositions.add(new Vector2(4.0f,10f));
     planepositions.add(new Vector2(3.8f,10.93f));
     planepositions.add(new Vector2(4.23f,10.93f));
     planepositions.add(new Vector2(4f,11.85f));
     planepositions.add(new Vector2(3.6f,12.75f));
     planepositions.add(new Vector2(4.03f,12.75f));
     planepositions.add(new Vector2(4.43f,12.75f));
     planepositions.add(new Vector2(3.8f,13.70f));
     planepositions.add(new Vector2(4.23f,13.70f));


        general = new Texture("general.png");
        diceOne = new Texture("diceOne.png");
        diceTwo = new Texture("diceTwo.png");
        diceThree = new Texture("diceThree.png");
        diceFour = new Texture("diceFour.png");
        diceFive = new Texture("diceFive.png");
        diceSix = new Texture("diceSix.png");
        part = new Texture("part.png");
        mark3 = new Texture("mark3.png");
        mark2= new Texture("mark2.png");
        mark1= new Texture("mark1.png");
        diceTextures = new Texture[]{diceOne, diceTwo, diceThree, diceFour, diceFive, diceSix};

        wheelswitch1 = new Sprite(part);
        wheelswitch2 = new Sprite(part);
        wheelswitch3 = new Sprite(part);
        wheelsprite = new Sprite[]{wheelswitch1, wheelswitch2, wheelswitch3};

        flapswitch1 = new Sprite(part);
        flapswitch2 = new Sprite(part);
        flapswitch3 = new Sprite(part);
        flapswitch4 = new Sprite(part);
        flapsprite = new Sprite[]{flapswitch1, flapswitch2, flapswitch3, flapswitch4};

        mark3sprite = new Sprite(mark3);
        mark3sprite.setPosition(4.11f, 4.83f);
        mark3sprite.setSize(0.25f, 0.4f);
        mark3sprite.setOrigin(mark3sprite.getWidth() / 2, mark3sprite.getHeight() / 2);
        mark3sprite.setRotation(-40);

//4.11f, 4.83f //amgle -40
//4.6f, 4.55f // -25
//5.1f, 4.43f// -13
// 5.7f, 4.45f //9

        mark2sprite= new Sprite(mark2);
        mark2sprite.setPosition(6.2f,4.58f);
        mark2sprite.setSize(0.25f,0.4f);
        mark2sprite.setOrigin(mark2sprite.getWidth() / 2, mark2sprite.getHeight() / 2);
        mark2sprite.setRotation(27);

        //6.2f,4.58f   27
        //6.7f,4.87f   36
       // 7.1f,5.26f  50
        //7.29f,5.75f 69
        //7.37f,6.27f  87
        breakswitch1 = new Sprite(part);
        breakswitch2 = new Sprite(part);
        breakswitch3 = new Sprite(part);
        breaksprite = new Sprite[]{breakswitch1, breakswitch2, breakswitch3};

        mark1sprite= new Sprite(mark1);
        mark1sprite.setPosition(4.12f,3.10f);
        mark1sprite.setSize(0.25f,0.4f);
        mark1sprite.setOrigin(mark2sprite.getWidth() / 2, mark2sprite.getHeight() / 2);
        mark1sprite.setRotation(-40);

        //4.12f,3.10f -40
        //4.6f,2.8f   -27
        //5.72f,2.69f  12
        //6.71f,3.14f  45

        dice1sprite = new Sprite(diceOne);
        dice2sprite = new Sprite(diceTwo);
        dice3sprite = new Sprite(diceThree);
        dice4sprite = new Sprite(diceFour);
        dice5sprite = new Sprite(diceFive);
        dice6sprite = new Sprite(diceSix);
        diceSprite = new Sprite[]{dice1sprite, dice2sprite, dice3sprite, dice4sprite, dice5sprite, dice6sprite};

        cup1sprite= new Sprite(cup);
        cup2sprite= new Sprite(cup);
        cup3sprite= new Sprite(cup);

        cupsprite= new Sprite[]{cup1sprite,cup2sprite,cup3sprite };

        cuppositions= new ArrayList<>(3);
        for( int i=0;i<3;i++){
            cuppositions.add(new Vector2(1.3f,1.5f-(i*0.5f)));
        }

       /* cupsprite.setPosition(1.3f,0.5f);   //cup position 2.58  0.30   ,3.28  0.30,   2.58f  0.91f
        cupsprite.setSize(0.58f,0.42f);// starting pos 1.3f 1.5f,  1.3f 1.0f
*/
        /*dice1sprite.setPosition(-4.2f,5.5f);
        dice1sprite.setSize(1.1f,1.1f);*/


        touchPos = new Vector2();

        spriteBatch = new SpriteBatch(); // Create SpriteBatch for rendering
        camera = new OrthographicCamera();  // Create OrthographicCamera
        viewport = new FitViewport(16, 9, camera);  // Set the world size (e.g., 16:9 aspect ratio)

        currentDiceValues = new ArrayList<>(4);
        pilotDiceRegions = new ArrayList<Rectangle>(4);
        copilotDiceRegions = new ArrayList<Rectangle>(4);


        possiblePilotRegions = new ArrayList<Rectangle>();
        possiblePilotRegions.add(new Rectangle(3.38f, 7.01f, 0.7f, 0.7f));  //index 0 for orientation
        possiblePilotRegions.add(new Rectangle(4.13f, 3.79f, 0.7f, 0.7f));  // index 1 for engine

        possiblePilotRegions.add(new Rectangle(2.29f, 7.15f, 0.7f, 0.7f));  // index 2 for rocket

        possiblePilotRegions.add(new Rectangle(2.29f, 5.11f, 0.7f, 0.7f));  // index 3 for wheel1
        possiblePilotRegions.add(new Rectangle(2.29f, 3.68f, 0.7f, 0.7f));  // index 4 for wheel2
        possiblePilotRegions.add(new Rectangle(2.29f, 2.25f, 0.7f, 0.7f));  // index 5 for wheel3

        possiblePilotRegions.add(new Rectangle(4.15f, 1.89f, 0.7f, 0.7f));  // index 6 for brake1
        possiblePilotRegions.add(new Rectangle(5.22f, 1.89f, 0.7f, 0.7f));  // index 7 for brake2
        possiblePilotRegions.add(new Rectangle(6.29f, 1.89f, 0.7f, 0.7f));  // index 8 for brake3


        possibleCopilotRegions = new ArrayList<Rectangle>();
        possibleCopilotRegions.add(new Rectangle(7.03f, 7.01f, 0.7f, 0.7f));  //index 0 for orientation
        possibleCopilotRegions.add(new Rectangle(6.28f, 3.79f, 0.7f, 0.7f));  // index 1 for engine
        possibleCopilotRegions.add(new Rectangle(8.13f, 8.12f, 0.7f, 0.7f));  // index 2 for rocket1
        possibleCopilotRegions.add(new Rectangle(8.13f, 7.15f, 0.7f, 0.7f));  // index 3 for rocket2
        possibleCopilotRegions.add(new Rectangle(8.13f, 5.11f, 0.7f, 0.7f));  // index 4 for flap1
        possibleCopilotRegions.add(new Rectangle(8.13f, 3.68f, 0.7f, 0.7f));  // index 5 for flap2
        possibleCopilotRegions.add(new Rectangle(8.13f, 2.25f, 0.7f, 0.7f));  // index 6 for flap3
        possibleCopilotRegions.add(new Rectangle(8.13f, 0.81f, 0.7f, 0.7f));  // index 7 for flap4

         possibleCoffeeRegions= new ArrayList<Rectangle>();
        possibleCoffeeRegions.add(new Rectangle(4.15f,0.3f,0.7f,0.7f));
        possibleCoffeeRegions.add(new Rectangle(5.22f,0.3f,0.7f,0.7f));
        possibleCoffeeRegions.add(new Rectangle(6.29f,0.3f,0.7f,0.7f));

        cupRegions= new ArrayList<Rectangle>();
        cupRegions.add( new Rectangle(2.58f,0.91f,0.58f,0.42f));
        cupRegions.add( new Rectangle(2.58f,0.30f,0.58f,0.42f));
        cupRegions.add( new Rectangle(3.28f,0.30f,0.58f,0.42f));


        turn = true;
        //initial pilot dice positions
        replace = false;
        incordec=true;
        cupstate= new boolean[]{false,false,false};

        pilotDicePositions = new ArrayList<>(4);


        for (int i = 0; i < 4; i++) {
            pilotDicePositions.add(new Vector2(-2.0f, 5.5f - (i * 1.4f))); // Example default positions
        }

        //initial copilot dice positions
        copilotDicePositions = new ArrayList<>(4);
        for (int i = 0; i < 4; i++) {
            copilotDicePositions.add(new Vector2(11.8f, 5.5f - (i * 1.4f))); // Example default positions
        }

        wheelswitchposition = new ArrayList<>(3);
        for (int i = 0; i < 3; i++) {
            wheelswitchposition.add(new Vector2(2.53f, 4.52f - (i * 1.42f)));
        }

        flapswitchposition = new ArrayList<>(4);
        for (int i = 0; i < 4; i++) {
            flapswitchposition.add(new Vector2(8.4f, 4.54f - (i * 1.43f)));

        }

        breakswitchposition = new ArrayList<>(4);
        for (int i = 0; i < 3; i++) {
            breakswitchposition.add(new Vector2(4.41f +(i*1.06f), 1.33f));
        }


    }


    @Override
    public void resize(int width, int height) {
        // Update the viewport when the window is resized
        viewport.update(width, height, true);

    }


    @Override
    public void render(float delta) {
        input();
        draw();

    }


    public void input() {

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

        if(pilotDiceRegions==null && copilotDiceRegions==null && pilot.diceValues!=null){
            nextRound();
        }

if(turn==true) {
    if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {

        if (turn == true) {
            System.out.println("controllerrolldice called from screen");
            controller.rollPilotDice();
            System.out.println(pilot.diceValues.get(0));
            System.out.println(pilot.diceValues.get(1));
            setPilotRegions();
            System.out.println(pilot.rollState);
        }
    }

    if (Gdx.input.justTouched() && pilot.rollState) {
        System.out.println("touch works");
        touchPos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
        viewport.unproject(touchPos); // Convert the units to the world units of the viewport
        // Check if the touch is inside any dice region
        for (int i = 0; i < pilotDiceRegions.size(); i++) {
            Rectangle diceRegion = pilotDiceRegions.get(i);
            if (diceRegion != null && diceRegion.contains(touchPos.x, touchPos.y)) {
                // Handle dice selection
                if (replace && pilot.placedDice.get(i) == false){
                    controller.addreroll(i); }

                if((pilot.coffee[0]==true || pilot.coffee[1]==true|| pilot.coffee[2]==true) && pilot.coffeestate){

                    for( int j=2;j>=0;j--){

                        if(pilot.coffee[j] && cupstate[j]) {
                            controller.setcoffeeuse(pilot.diceValues.get(i),incordec);
                            if (j == 0) {
                                cuppositions.get(j).set(1.3f, 1.5f);
                                cupstate[j]=false;
                            }
                            if (j == 1) {
                                cuppositions.get(j).set(1.3f, 1.0f);
                                cupstate[j]=false;

                            }
                            if (j == 2) {
                                cuppositions.get(j).set(1.3f, 0.5f);
                                cupstate[j]=false;

                            }
                            if(incordec) {
                                controller.pilotUseCoffee(i, true);
                            }
                            if(!incordec){
                                controller.pilotUseCoffee(i,false);
                            }

                            break;
                        }

                        }
                    }

                    if (replace == false) {
                    controller.selectPilotDices(i);
                    System.out.println("Selected dice: " + pilot.diceValues.get(i));
                    System.out.println("selcted_pilotdice_index " + pilot.getSelectedDice());

                    // Set flag to prevent further touch handling
                }


            }
        }
    }

    if(Gdx.input.isKeyJustPressed(Input.Keys.N) && replace  ){
        controller.reroll();
    }

    if(Gdx.input.isKeyJustPressed(Input.Keys.Q)){
        System.out.println("next round");
        nextRound();
    }

    if((Gdx.input.isKeyJustPressed(Input.Keys.C))&& (player.coffee[0] ||  player.coffee[1] ||  player.coffee[2]) ){
        System.out.println("coffee state before "+pilot.coffeestate);
        System.out.println("c pressed");
        pilot.coffeestate=true;
        System.out.println("coffee state after "+pilot.coffeestate);
    }

   if(pilot.coffeestate) {
       if (Gdx.input.isKeyJustPressed(Input.Keys.V)) {
           incordec = true;
           System.out.println("y pressed");
           System.out.println("incordec is ::" + incordec);
       }
       if (Gdx.input.isKeyJustPressed(Input.Keys.X)) {
           incordec = false;
           System.out.println("x pressed");

           System.out.println("incordec is ::" + incordec);
       }
   }


    if (Gdx.input.justTouched() && pilot.DiceSelected_index != -1 && pilot.placedDice.get(pilot.DiceSelected_index) == false) {
        int selected = pilot.DiceSelected_index;
        touchPos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
        viewport.unproject(touchPos); // Convert the units to the world units of the viewport
        // Check if the touch is inside any board region
        if (possiblePilotRegions.get(0).contains(touchPos.x, touchPos.y) && pilot.orientationState == 0) {
            System.out.println("orientation selected");
            System.out.println(pilot.orientationState);
            controller.pilotorientation();

            System.out.println(pilot.orientationState);
            if(pilot.orientationState==1){
                pilotDiceRegions.set(selected, null);
            pilotDicePositions.get(selected).set(3.38f, 7.01f);
            controller.partangle(0,pilot.diceValues.get(selected),true);
            axisSprite.setRotation(planeAngle.getAngle());
            turn=false;
        }

        }
        if (possiblePilotRegions.get(1).contains(touchPos.x, touchPos.y) && pilot.engineState == 0) {
            System.out.println("engine selected");
            System.out.println(pilot.engineState);
            controller.pilotengine();

            System.out.println(pilot.engineState);
            if(pilot.engineState==1){

            pilotDiceRegions.set(selected, null);
            pilotDicePositions.get(selected).set(4.13f, 3.79f);
            controller.partengine(0,pilot.diceValues.get(selected),turn);
           if(engine.getWin()) {
               if (engine.getSpeed() == 1) {

                   strip1sprite.setPosition(3.3f, strip1sprite.getY() - 0.94f);
                   for (int i = 0; i < planepositions.size(); i++) {
                       Vector2 position = planepositions.get(i);
                       position.y -= 0.94f;
                   }

               }
               if (engine.getSpeed() == 2) {
                   strip1sprite.setPosition(3.3f, strip1sprite.getY() - 1.88f);
                   for (int i = 0; i < planepositions.size(); i++) {
                       Vector2 position = planepositions.get(i);
                       position.y -= 1.88f;
                   }
               }
               controller.partairportpos(engine.getSpeed());
               System.out.println("air pos"+airport.getcurrpos());
           }
           turn =false;}
        }

        if (possiblePilotRegions.get(2).contains(touchPos.x, touchPos.y) && pilot.rocketState == 0) {
            System.out.println("rocket selected");
            System.out.println(pilot.rocketState);


            controller.pilotrocket();


            System.out.println(pilot.rocketState);
            if(pilot.rocketState==1){
            pilotDiceRegions.set(selected, null);
            pilotDicePositions.get(selected).set(2.29f, 7.15f);

            controller.partradio(0,pilot.diceValues.get(selected),true);
                if(airport.getcurrpos()+pilot.diceValues.get(selected)-1==2){
                    if(airport.getapproachplanes(2)==0){
                    planepositions.get(0).set(2f,9f);
                    }
                }

                if(airport.getcurrpos()+pilot.diceValues.get(selected)-1==3){
                    if(airport.getapproachplanes(3)==1){
                        planepositions.get(1).set(1.8f,10f);
                    }
                    if(airport.getapproachplanes(3)==0){
                        planepositions.get(2).set(2.2f,10f);
                    }
                }

                if(airport.getcurrpos()+pilot.diceValues.get(selected)-1==4){
                    if(airport.getapproachplanes(4)==0){
                        planepositions.get(3).set(2f,11f);
                    }
                }

                if(airport.getcurrpos()+pilot.diceValues.get(selected)-1==5){
                    if(airport.getapproachplanes(5)==2){
                        planepositions.get(4).set(1.6f,12f);
                    }
                    if(airport.getapproachplanes(5)==1){
                        planepositions.get(5).set(2f,12f);
                    }
                    if(airport.getapproachplanes(5)==0){
                        planepositions.get(6).set(2.4f,12f);
                    }
                }

                if(airport.getcurrpos()+pilot.diceValues.get(selected)-1==6){

                    if(airport.getapproachplanes(6)==1){
                        planepositions.get(8).set(1.8f,13f);
                    }
                    if(airport.getapproachplanes(6)==0){
                        planepositions.get(9).set(2.2f,13f);
                    }
                }



                turn =false;
            }


        }

        for (int i = 0; i < 3; i++) {
            if (possiblePilotRegions.get(i + 3).contains(touchPos.x, touchPos.y) && pilot.wheelsState[i] == false) {
                System.out.println("wheel" + i + " selected");
                System.out.println(pilot.wheelsState[i]);
                controller.pilotwheels(i);
                System.out.println(pilot.wheelsState[i]);



                if (pilot.wheelsState[i]) {
                    controller.partwheels(i,pilot.diceValues.get(selected),turn);
                    pilotDiceRegions.set(selected, null);
                    pilotDicePositions.get(selected).set(2.29f, 5.11f - (i * 1.43f));
                    Vector2 position= wheelswitchposition.get(i);
                    wheelswitchposition.get(i).set(position.x-0.3f,position.y);
                    if(wheels.getCurrentPosition()==6){
                        mark3sprite.setPosition(4.6f,4.55f);
                        mark3sprite.setRotation(-25);
                    }
                    if(wheels.getCurrentPosition()==7){
                        mark3sprite.setPosition(5.1f,4.43f);
                        mark3sprite.setRotation(-13);
                    }

                    if(wheels.getCurrentPosition()==8){
                        mark3sprite.setPosition(5.7f,4.45f);
                        mark3sprite.setRotation(9);
                    }

                    turn =false;
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            if (possiblePilotRegions.get(i + 6).contains(touchPos.x, touchPos.y) && pilot.brakesState[i] == false) {
                System.out.println("brake" + i + " selected");
                System.out.println(pilot.brakesState[i]);
                controller.pilotbrakes(i);

                System.out.println(pilot.brakesState[i]);
                if (pilot.brakesState[i]) {
                    controller.partbreaks(i,pilot.diceValues.get(selected),turn);

                    pilotDiceRegions.set(selected, null);
                    pilotDicePositions.get(selected).set(4.15f + (i * 1.07f), 1.89f);

                    Vector2 position= breakswitchposition.get(i);
                    breakswitchposition.get(i).set(position.x-0.3f,position.y);
                    if(breaks.getCurrentPosition()==1){
                        mark1sprite.setPosition(4.6f,2.8f);
                        mark1sprite.setRotation(-27);
                    }
                    if(breaks.getCurrentPosition()==2){
                        mark1sprite.setPosition(5.72f,2.69f);
                        mark1sprite.setRotation(12);
                    }
                    if(breaks.getCurrentPosition()==3){
                        mark1sprite.setPosition(6.71f,3.14f);
                        mark1sprite.setRotation(45);
                    }


                    turn =false;
                }
            }  //4.12f,3.10f -40
            //4.6f,2.8f   -27
            //5.72f,2.69f  12
            //6.71f,3.14f  45
        }

        for (int i = 0; i < 3; i++) {
            if (possibleCoffeeRegions.get(i).contains(touchPos.x, touchPos.y) && pilot.coffee[i] == false && !cupstate[i]) {
                System.out.println("coffee" + i + " selected");
                System.out.println(pilot.coffee[i]);
                controller.pilotsetcoffee(i);

                System.out.println(pilot.coffee[i]);
                if (pilot.coffee[i]) {
                    if(i==0 && !cupstate[0]){cuppositions.get(0).set(2.58f,0.91f);
                    cupstate[0]= true;
                    }
                    if(i==1 && !cupstate[1]){cuppositions.get(1).set(2.58f,0.30f);
                    cupstate[1]=true;
                    }

                    if(i==2 && !cupstate[2]) {cuppositions.get(2).set(3.28f,0.30f);
                    cupstate[2]=true;
                    }  //2.58  0.30   ,3.28  0.30,   2.58f  0.91f

                    controller.partcoffeeset(i,pilot.diceValues.get(selected));

                    pilotDiceRegions.set(selected, null);
                    pilotDicePositions.get(selected).set(4.15f + (i * 1.07f), 0.3f);
                    turn =false;
                }//4.15f,0.3f      5.22f,0.3f       6.29f,0.3f
            }
        }



    }
}




        if(turn==false) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {

                    System.out.println("controllerrolldice called from screen");
                    controller.rollcopilotDice();
                System.out.println(copilot.diceValues.get(0));
                System.out.println(copilot.diceValues.get(1));
                    setcopilotRegions();
                    System.out.println(copilot.rollState);

                }


            if (Gdx.input.justTouched() && copilot.rollState) {
                System.out.println("touch works");
                touchPos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
                viewport.unproject(touchPos); // Convert the units to the world units of the viewport
                // Check if the touch is inside any dice region
                for (int i = 0; i < copilotDiceRegions.size(); i++) {
                    Rectangle diceRegion = copilotDiceRegions.get(i);
                    if (diceRegion!=null && diceRegion.contains(touchPos.x, touchPos.y)) {
                        if (replace && copilot.placedDice.get(i) == false){
                            controller.addreroll(i);
                        }

                        if((copilot.coffee[0]==true || copilot.coffee[1]==true|| copilot.coffee[2]==true) && copilot.coffeestate){

                            for( int j=2;j>=0;j--){
                                if(player.coffee[j] && cupstate[j]){
                                    controller.setcoffeeuse(copilot.diceValues.get(i),incordec);

                                    if(j==0){   cuppositions.get(j).set(1.3f,1.5f);
                                    cupstate[j]=false;}
                                    if(j==1){ cuppositions.get(j).set(1.3f,1.0f);
                                        cupstate[j]=false;}
                                    if(j==2){ cuppositions.get(j).set(1.3f,0.5f);
                                        cupstate[j]=false;}



                                if(incordec){
                                    controller.copilotUseCoffee(i,true);
                                }
                                if(!incordec){
                                    controller.copilotUseCoffee(i,false);
                                }


                                break;
                                }

                            }



                            }



                        if (replace == false) {
                            controller.selectCopilotDices(i);
                            System.out.println("Selected dice: " + copilot.diceValues.get(i));
                            System.out.println("selcted_copilotdice_index " + copilot.getSelectedDice());

                            // Set flag to prevent further touch handling
                        }

                    }
                }


            }


            if(Gdx.input.isKeyJustPressed(Input.Keys.N) && replace){
                controller.creroll();
            }

            if((Gdx.input.isKeyJustPressed(Input.Keys.C)) && (copilot.coffee[0] || copilot.coffee[0] || copilot.coffee[0])) {
                System.out.println("before c pressed"+copilot.coffeestate);
                System.out.println("c pressed");
                copilot.coffeestate = true;

                System.out.println("after c pressed"+copilot.coffeestate);


            }

            if (copilot.coffeestate) {
                if (Gdx.input.isKeyJustPressed(Input.Keys.V)) {
                    System.out.println("v pressed");
                    incordec = true;
                    System.out.println(incordec);
                }
                if (Gdx.input.isKeyJustPressed(Input.Keys.X)) {
                    System.out.println("x pressed");
                    incordec = false;
                    System.out.println(incordec);

                }
            }


            if (Gdx.input.justTouched() && copilot.DiceSelected_index != -1 && copilot.placedDice.get(copilot.DiceSelected_index) == false) {
                int selected = copilot.DiceSelected_index;
                touchPos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
                viewport.unproject(touchPos); // Convert the units to the world units of the viewport
                // Check if the touch is inside any board region
                if (possibleCopilotRegions.get(0).contains(touchPos.x, touchPos.y) && copilot.orientationState == 0) {
                    System.out.println("orientation selected");
                    System.out.println(copilot.orientationState);
                    controller.copilotorientation();


                    System.out.println(copilot.orientationState);
                    if(copilot.orientationState==1){
                    copilotDiceRegions.set(selected, null);
                    copilotDicePositions.get(selected).set(7.03f,7.01f);}
                    controller.partangle(1,copilot.diceValues.get(selected),true);
                    axisSprite.setRotation(planeAngle.getAngle());

                    turn =true;
                }
                if (possibleCopilotRegions.get(1).contains(touchPos.x, touchPos.y) && copilot.engineState == 0) {
                    System.out.println("engine selected");
                    System.out.println(copilot.engineState);
                    controller.copilotengine();
                    System.out.println(copilot.engineState);

                    if(copilot.engineState==1){
                         copilotDiceRegions.set(selected, null);
                    copilotDicePositions.get(selected).set(6.28f,3.79f);
                    controller.partengine(1,copilot.diceValues.get(selected),turn);

                    if(engine.getWin()) {
                            if (engine.getSpeed() == 1) {
                                strip1sprite.setPosition(3.3f, strip1sprite.getY() - 0.94f);
                                for (int i = 0; i < planepositions.size(); i++) {
                                    Vector2 position = planepositions.get(i);
                                    position.y -= 0.94f;
                                }
                            }
                            if (engine.getSpeed() == 2) {
                                strip1sprite.setPosition(3.3f, strip1sprite.getY() - 1.88f);
                                for (int i = 0; i < planepositions.size(); i++) {
                                    Vector2 position = planepositions.get(i);
                                    position.y -= 1.88f;
                                }
                            }
                        controller.partairportpos(engine.getSpeed());
                        System.out.println("air pos"+airport.getcurrpos());
                        }
                    turn =true;
                    }

                }

                for (int i = 0; i < 2; i++) {
                if (possibleCopilotRegions.get(i+2).contains(touchPos.x, touchPos.y) && copilot.rocketState[i] == false) {
                    System.out.println("rocket selected");
                    System.out.println(copilot.rocketState[i]);


                    controller.copilotrocket(i);


                    System.out.println(copilot.rocketState[i]);
                    if(copilot.rocketState[i]){
                        copilotDiceRegions.set(selected, null);
                    copilotDicePositions.get(selected).set(8.13f, 8.12f - (i*0.97f));} //8.13f,7.15f
                    controller.partradio(i+1,copilot.diceValues.get(selected),false);
                    if(airport.getcurrpos()+copilot.diceValues.get(selected)-1==2){
                        if(airport.getapproachplanes(2)==0){
                            planepositions.get(0).set(2f,9f);
                        }
                    }

                    if(airport.getcurrpos()+copilot.diceValues.get(selected)-1==3){
                        if(airport.getapproachplanes(3)==1){
                            planepositions.get(1).set(1.8f,10f);
                        }
                        if(airport.getapproachplanes(3)==0){
                            planepositions.get(2).set(2.2f,10f);
                        }
                    }

                    if(airport.getcurrpos()+copilot.diceValues.get(selected)-1==4){
                        if(airport.getapproachplanes(4)==0){
                            planepositions.get(3).set(2f,11f);
                        }
                    }

                    if(airport.getcurrpos()+copilot.diceValues.get(selected)-1==5){
                        if(airport.getapproachplanes(5)==2){
                            planepositions.get(4).set(1.6f,12f);
                        }
                        if(airport.getapproachplanes(5)==1){
                            planepositions.get(5).set(2f,12f);
                        }
                        if(airport.getapproachplanes(5)==0){
                            planepositions.get(6).set(2.4f,12f);
                        }
                    }

                    if(airport.getcurrpos()+copilot.diceValues.get(selected)-1==6){

                        if(airport.getapproachplanes(6)==1){
                            planepositions.get(8).set(1.8f,13f);
                        }
                        if(airport.getapproachplanes(6)==0){
                            planepositions.get(9).set(2.2f,13f);
                        }
                    }

                    turn =true;

                }
                }


            for (int i = 0; i < 4; i++) {
                if (possibleCopilotRegions.get(i + 4).contains(touchPos.x, touchPos.y) && copilot.flaps[i] == false) {
                    System.out.println("flaps" + i + " selected");
                    System.out.println(copilot.flaps[i]);
                    controller.copilotflaps(i);


                    System.out.println(copilot.flaps[i]);
                    if (copilot.flaps[i]) {
                        controller.partflaps(i,copilot.diceValues.get(selected),false);
                        Vector2 position= flapswitchposition.get(i);
                        flapswitchposition.get(i).set(position.x-0.3f,position.y);
                        if(flaps.getCurrentPosition()==10){
                            mark2sprite.setPosition(6.7f,4.87f);
                            mark2sprite.setRotation(36);
                        }
                        if(flaps.getCurrentPosition()==11){
                            mark2sprite.setPosition(7.1f,5.26f);
                            mark2sprite.setRotation(50);
                        }
                        if(flaps.getCurrentPosition()==12){
                            mark2sprite.setPosition(7.29f,5.75f);
                            mark2sprite.setRotation(69);
                        }
                        if(flaps.getCurrentPosition()==13){
                            mark2sprite.setPosition(7.37f,6.27f);
                            mark2sprite.setRotation(87);
                        }

                        copilotDiceRegions.set(selected, null);
                        copilotDicePositions.get(selected).set(8.13f, 5.11f - (i * 1.43f));
                        turn =true;

                    }
                }
            }


                for (int i = 0; i < 3; i++) {
                    if (possibleCoffeeRegions.get(i).contains(touchPos.x, touchPos.y) && copilot.coffee[i] == false && !cupstate[i]) {
                        System.out.println("coffee" + i + " selected");
                        System.out.println(copilot.coffee[i]);
                        controller.copilotsetcoffee(i);

                        System.out.println(pilot.coffee[i]);
                        if (copilot.coffee[i]) {

                            if(i==0 && !cupstate[0]){cuppositions.get(0).set(2.58f,0.91f);
                                cupstate[0]= true;

                            }
                            if(i==1 && !cupstate[1]){cuppositions.get(1).set(2.58f,0.30f);
                                cupstate[1]=true;
                            }

                            if(i==2 && !cupstate[2]) {cuppositions.get(2).set(3.28f,0.30f);
                                cupstate[2]=true;
                            }  //2.58  0.30   ,3.28  0.30,   2.58f  0.91f

                            controller.partcoffeeset(i,copilot.diceValues.get(selected));
                            copilotDiceRegions.set(selected, null);
                            copilotDicePositions.get(selected).set(4.15f + (i * 1.07f), 0.3f);
                            turn =true;
                        }//4.15f,0.3f      5.22f,0.3f       6.29f,0.3f
                    }
                }

        }


        }


    }






        public void setPilotRegions() {
            System.out.println("regions made");
            pilotDiceRegions.clear();
            for (int i = 0; i < pilot.diceValues.size(); i++) {
                float diceY = 5.5f- (i * 1.4f); // Space between dice
                Rectangle diceRegion = new Rectangle(-2.0f ,diceY, 0.7f, 0.7f);
                pilotDiceRegions.add(diceRegion);

            }

        }

    public void setcopilotRegions() {

        copilotDiceRegions.clear();
        for (int i = 0; i < copilot.diceValues.size(); i++) {
            float diceY = 5.5f- (i * 1.4f); // Space between dice
            Rectangle diceRegion = new Rectangle(11.8f ,diceY, 0.7f, 0.7f);
            copilotDiceRegions.add(diceRegion);

        }
        System.out.println("regions made");
    }




    public void drawPilotDice(){
        for (int i = 0; i < pilot.diceValues.size(); i++) {
            int val = pilot.diceValues.get(i);
            Sprite diceSprite = this.diceSprite[val - 1];
            Vector2 position = pilotDicePositions.get(i);

            diceSprite.setPosition(position.x, position.y);
            diceSprite.setSize(0.6f, 0.6f);
            diceSprite.draw(spriteBatch);

        }

    }



        public void drawCopilotDice() {
            for (int i = 0; i < copilot.diceValues.size(); i++) {
                int val = copilot.diceValues.get(i);
                Sprite diceSprite = this.diceSprite[val - 1];
                Vector2 position = copilotDicePositions.get(i);

                diceSprite.setPosition(position.x, position.y);
                diceSprite.setSize(0.6f, 0.6f);
                diceSprite.draw(spriteBatch);

            }
        }

        public void drawwheelswitch() {
            for (int i = 0; i < wheelswitchposition.size(); i++) {
                Sprite sprite = this.wheelsprite[i];
                sprite.setSize(0.4f, 0.4f);
                Vector2 position = wheelswitchposition.get(i);
                sprite.setPosition(position.x, position.y);
                sprite.draw(spriteBatch);

            }
        }





    public void drawflapswitch(){
        for(int i=0;i<flapswitchposition.size();i++){
            Sprite sprite=this.flapsprite[i];
            sprite.setSize(0.4f,0.4f);
            Vector2 position= flapswitchposition.get(i);
            sprite.setPosition(position.x,position.y);
            sprite.draw(spriteBatch);
        }

    }


    public void drawbreakswitch(){
        for(int i=0;i<breakswitchposition.size();i++){
            Sprite sprite=this.breaksprite[i];
            sprite.setSize(0.4f,0.4f);
            Vector2 position= breakswitchposition.get(i);
            sprite.setPosition(position.x,position.y);
            sprite.draw(spriteBatch);
        }

    }

    public void drawcups() {
        for (int i = 0; i < cuppositions.size(); i++) {
            Sprite sprite = this.cupsprite[i];
            sprite.setSize(0.58f, 0.42f);
            Vector2 position = cuppositions.get(i);
            sprite.setPosition(position.x, position.y);
            sprite.draw(spriteBatch);
        }
    }

    public void drawplanes(){
        for(int i=0;i<planepositions.size();i++){
            Sprite sprite=this.planeSprite[i];
            sprite.setSize(0.4f,0.5f);
            Vector2 position= planepositions.get(i);
            sprite.setPosition(position.x,position.y);
            sprite.draw(spriteBatch);

        }

    }

    public void nextRound(){
        controller.nextRound();
        pilotDicePositions.clear();
        copilotDicePositions.clear();
        float newstrippos= strip2sprite.getY()-0.94f;
        strip2sprite.setPosition(5.92f,newstrippos);
        for (int i = 0; i < 4; i++) {
            pilotDicePositions.add(new Vector2(-2.0f, 5.5f - (i * 1.4f))); // Example default positions
        }

        //initial copilot dice positions
        copilotDicePositions = new ArrayList<>(4);
        for (int i = 0; i < 4; i++) {
            copilotDicePositions.add(new Vector2(11.8f, 5.5f - (i * 1.4f))); // Example default positions
        }



    }






    public void draw(){
        // Clear the screen

        camera.zoom = 1.0f;
        ScreenUtils.clear(0.2f, 0.2f, 0.25f, 1f);

        if(turn) {
            camera.position.x = Math.max(minCameraX, Math.min(maxCameraX-9f, camera.position.x));
            camera.position.y = Math.max(minCameraY, Math.min(maxCameraY, camera.position.y));
        }
        else {
            camera.position.x = Math.max(minCameraX+7f, Math.min(maxCameraX, camera.position.x));
            camera.position.y = Math.max(minCameraY, Math.min(maxCameraY, camera.position.y));
        }



        camera.update();
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);


        spriteBatch.begin();
        strip1sprite.draw(spriteBatch);
        strip2sprite.draw(spriteBatch);
        drawplanes();

        spriteBatch.draw(newboard1,2f,0f,7f,9f);
        axisSprite.draw(spriteBatch);

spriteBatch.draw(pilotim,-5.7f, 2.1f,3f,3.5f);
spriteBatch.draw(ptag,-3.1f,7.7f,3.1f,1.8f);

spriteBatch.draw(copilotim,13.3f, 2.1f,3f,3.5f);
spriteBatch.draw(cotag,10.6f,7.7f,3.1f,1.8f);




drawwheelswitch();
drawflapswitch();
drawbreakswitch();
drawcups();
mark3sprite.draw(spriteBatch);
mark2sprite.draw(spriteBatch);
mark1sprite.draw(spriteBatch);

//cupsprite.draw(spriteBatch);


        /*spriteBatch.draw(part,4.41f,1.33f,0.4f,0.4f);
        spriteBatch.draw(part,5.47f,1.33f,0.4f,0.4f);
        spriteBatch.draw(part,6.53f,1.33f,0.4f,0.4f);
*/




          drawPilotDice();



            drawCopilotDice();


        spriteBatch.end();

    }






    @Override
    public void dispose() {
        // Dispose of the resources specific to this screen
        spriteBatch.dispose();
        newboard1.dispose();
        strip_1.dispose();
        strip_2.dispose();
        cup.dispose();
        part.dispose();
        diceOne.dispose();
        diceTwo.dispose();
        diceThree.dispose();
        diceFour.dispose();
        diceFive.dispose();
        diceSix.dispose();

        pilotim.dispose();
        ptag.dispose();
        copilotim.dispose();
        cotag.dispose();

        plane.dispose();
        mark3.dispose();
        mark2.dispose();
        mark1.dispose();
        axis.dispose();
    }











    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

}
