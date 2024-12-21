package com.quantumcraft.skyteam;


import com.badlogic.gdx.Game;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class Controller {

    private GameScreen gameScreen;
private Player player;
private Pilot pilot;
private Copilot copilot;
    public Controller() {


    }


    public void setPilot(Pilot pilot) {
        this.pilot = pilot;
    }


    public void rollPilotDice() {
        if (pilot != null) {
            pilot.makePilotValues(); // Assuming this method sets dice values
            System.out.println("Pilot rollState updated to: " + pilot.rollState);
        } else {
            System.out.println("Pilot instance is null. Cannot roll dice.");
        }

}

   public void selectPilotDices(int index){
        pilot.Select_PilotDices(index);

   }

    public void rollCopilotDice(){
        copilot.makeCoPilotValues();

    }

    public void pilotorientation(){
        pilot.place_orientation();

    }

    public void pilotengine(){

        pilot.place_engine();
    }

    public void pilotrocket(){

        pilot.place_rocket();
    }

    public void pilotwheels(int field){
        pilot.place_wheels(field);
    }

    public void pilotbrakes(int field){
        pilot.place_brakes(field);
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

