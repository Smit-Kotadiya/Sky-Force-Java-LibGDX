package com.quantumcraft.skyteam;


import com.badlogic.gdx.Game;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import java.util.ArrayList;

public class Controller {

    private Game game;

// objects for handling the whole game

    private GameScreen gameScreen;
private Player player;
private Pilot pilot;
private Copilot copilot;
private Wheels wheels;
private Engine engine;
private Flaps flaps;
private Breaks breaks;
private Coffee coffee;
private PlaneAngle planeAngle;
private Airport airport;
private Radio radio;
private GameLogic gameLogic;
protected ArrayList<Integer> indices;

    public Controller(Game game) {
this.game=game;
indices= new ArrayList<>();  // arraylist storing the dices that need to be reroll
    }

// getting the instance of the game
    public Game getGame() {
        System.out.println("game was called");
        return game;
    }

    //
    public void setGameScreen(GameScreen gamescreen){
        this.gameScreen= gamescreen;
    }

    public GameScreen getGameScreen() {
        System.out.println("gamescreen was called");
        return gameScreen;
    }


//setting the instances of objects similar to the instances in the GameScreen

    public void setPlayer(Player player) {
        this.player = player;
    }
    public void setPilot(Pilot pilot) {
        this.pilot = pilot;
    }
    public void setCopilot(Copilot copilot) {
        this.copilot = copilot;
    }
    public void setWheels(Wheels wheels) {
        this.wheels = wheels;
    }
   public void setFlaps(Flaps flaps){  this.flaps=flaps; }
public void setBreaks(Breaks breaks){  this.breaks=breaks;}
    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    public void setCoffee(Coffee coffee) {
        this.coffee = coffee;
    }
    public void setPlaneAngle(PlaneAngle planeAngle) {
        this.planeAngle = planeAngle;
    }
    public  void setAirport(Airport airport){this.airport=airport;}
    public  void setRadio(Radio radio){this.radio=radio;}
public void setGameLogic(GameLogic gameLogic){  this.gameLogic=gameLogic;}




    // first two functions calling the function of roll dice in pilot and copilot

    public void rollPilotDice() {
        if (pilot != null) {
            pilot.makePilotValues(); //  this method sets dice values
            System.out.println("Pilot rollState updated to: " + pilot.rollState);
        } else {
            System.out.println("Pilot instance is null. Cannot roll dice.");
        }

}

    public void rollcopilotDice(){
        copilot.makeCoPilotValues();

    }


   public void selectPilotDices(int index){
        pilot.Select_PilotDices(index);

   }

    public void selectCopilotDices(int index){

        copilot.Select_CopilotDices(index);
    }


// calling orientation function
    public void pilotorientation(){
        pilot.place_orientation();

    }

    public void copilotorientation(){
        copilot.place_orientation();

    }


    // calling engine function in pilot and copilot
    public void pilotengine(){

        pilot.place_engine();
    }


    public void copilotengine(){

        copilot.place_engine();
    }


    // calling rocket functions in pilot and copilot
     public void pilotrocket(){

        pilot.place_rocket();
    }

    public void copilotrocket(int field){

        copilot.place_rocket(field);
    }

    public void pilotsetcoffee(int field){
        pilot.pilotPlacesCoffee(field);
    }

    public void copilotsetcoffee(int field){
        copilot.copilotPlacesCoffee(field);
    }


    public void pilotwheels(int field){
        pilot.place_wheels(field);
    }

    public void copilotflaps(int field){
        copilot.place_flaps(field);
    }

    public void pilotbrakes(int field){
        pilot.place_brakes(field);
    }



    // adding the dices that needs to be rerolled
    public void addreroll(int index){
        indices.add(index);
        System.out.println("reroll added");
    }

    public void reroll(){
        pilot.RerollState(indices);
        System.out.println("reroll called");
        indices.clear();
        gameLogic.reroll--;
    }

    public void creroll(){
        copilot.RerollState(indices);
        System.out.println("reroll called");
        indices.clear();
        gameLogic.reroll--;

    }











//these functions are called in the respective fields like flaps , wheels, breaks

    public void partwheels(int field, int value, Boolean role){

        wheels.placeDice(field,value,role);

    }

    public void partflaps(int field,int value, Boolean role){

        flaps.placeDice(field,value,role);
        System.out.println("flapin controller");
    }

    public void partbreaks(int field,int value, Boolean role){

        breaks.placeDice(field,value,role);
        System.out.println("breaks in controller");
    }


    public void partengine(int field,int value, Boolean role){

        engine.placeDice(field,value,role);
        System.out.println("engine in controller");
    }

    public void pilotUseCoffee( int diceindex,boolean risefall) {
        if (risefall) {
            pilot.useCoffeeRise(diceindex);
        }else{
            pilot.useCoffeeFall(diceindex);
        }

    }

    public void copilotUseCoffee( int diceindex,boolean risefall) {
        if (risefall) {
            copilot.useCoffeeRise(diceindex);
        } else {
copilot.useCoffeeFall(diceindex);
        }
    }

    public void partcoffeeset(int index, int dicevalue){
        coffee.placeDiceOnField(index,dicevalue);
    }

    public void setcoffeeuse(int dicevalue,boolean val){
        coffee.useCoffee(dicevalue,val);
    }

    public void partangle(int field,int dicevalue, boolean role){
        planeAngle.placeDice(field,dicevalue,role);
    }


    public void partradio(int field, int dicevalue,boolean role){
        System.out.println("rocket in controller");
        radio.placeDice(field,dicevalue,role);

    }

    public void partairportpos(int i){
        airport.setcurrpos(i);
    }



    // these function are the gamelogic function checking the conditions of winning or losing and also next round

public void logicCheckRound(){
        gameLogic.checkconditionds();
}

    public void logicCheckPlanes(){
        gameLogic.checkplanescondition();
    }

    public void logicCheckOrientation(){
        gameLogic.checkorientationcondition();
    }

    public void logicCheckWin(){
        gameLogic.winCheck();
    }



    public void nextRound(){
        pilot.resetAll();
        copilot.resetAll();
        planeAngle.resetRound();
        engine.resetRound();
        radio.resetRound();
        gameLogic.nextRound();
    }

    // Handle game logic and inputs during the GameScreen
//    public void handleGameInput() {
        // Example: Handle pause input (like pressing the 'P' key to pause the game)
      //  if (Gdx.input.isKeyJustPressed(Input.Keys.P)) {
    //    }

        // Handle other inputs (e.g., movement, dice rolling, etc.)
        //if (Gdx.input.isTouched()) {
            // Detect touches and perform actions in the game (e.g., place dice, etc.)
            // Example:
            // Handle dice selection or placement logic
        //}
    //}
}

