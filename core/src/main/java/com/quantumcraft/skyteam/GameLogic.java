package com.quantumcraft.skyteam;
import java.util.ArrayList;
import java.util.Scanner;
public class GameLogic {

    protected boolean gameOver;
    private Airport airport;
    private PlaneAngle angle;
    private Engine engine;
    private Breaks breaks;
    private Flaps flaps;
    private Wheels wheels;
    private Radio radio;
    private Coffee coffee;
    private Pilot pilot;
    private Copilot copilot;
    private ApproachTrack[] track;
    private Round[] round;
    protected int roundNumber, reroll;
    protected boolean currentPlayer;
    protected Round currentRound;
    protected ApproachTrack currentTrack;
    protected boolean gameWon;
    protected boolean wincheckatend;

    GameLogic(Airport airport, PlaneAngle angle, Engine engine, Breaks breaks,
              Wheels wheels, Flaps flaps, Radio radio, Coffee coffee, Pilot pilot, Copilot copilot) {
        wincheckatend = false;
        this.gameOver = false;
        this.gameWon = false;
        this.airport = airport;
        track = airport.getApproach();
        this.angle = angle;
        this.engine = engine;
        this.breaks = breaks;
        this.wheels = wheels;
        this.flaps = flaps;
        this.radio = radio;
        this.coffee = coffee;
        this.pilot = pilot;
        this.copilot = copilot;
        this.round = new Round[7];

        round[0] = new Round(6000, true, true, false);
        round[1] = new Round(5000, false, false, false);
        round[2] = new Round(4000, true, false, false);
        round[3] = new Round(3000, true, false, false);
        round[4] = new Round(2000, false, true, false);
        round[5] = new Round(1000, false, false, false);
        round[6] = new Round(0, true, false, true);

        roundNumber = -1;
        reroll = 0;
        Scanner in = new Scanner(System.in);
        startGame();
    }

    /*Starts the game*/
    public void startGame() {
        System.out.println("You have 30 seconds to decide for selecting your Roles: Pilot or Copilot");
        /*try {
            Thread.sleep(30_000);
        } catch (InterruptedException e) {
            System.out.println("Game interrupted. Proceeding to the next round...");
        }*/
        roundBegin();
    }

    /*Begins every Round*/
    public void roundBegin() {
        System.out.println("round begins");
        roundNumber += 1;
        System.out.println("curr round " + roundNumber);
        currentRound = round[roundNumber]; //changes round(height)


        if (currentRound.getReroll()) //checks for reroll token with new round
        {
            reroll++;
        }
        currentPlayer = currentRound.getcurrentPlayer(); //how is playing right now

        //Show Current Status
        System.out.println("The Board is ready, now " + currentPlayer + " goes first");
        System.out.println("Current Status: ");
        System.out.println("Plane is at " + currentRound.getHeight() + " meters of Height");
        System.out.println(airport.getDistancetoNearestPlane(roundNumber));
        System.out.println("Plane Angle is " + angle.getAngle() + " degrees(Hint: The Angle should stay between -30 to 30 degrees");
        System.out.println("You have " + reroll + " reroll Tokens");
        System.out.println((wheels.getCurrentPosition() + 1) + " Wheel(s) deployed");
        System.out.println((flaps.getCurrentPosition() + 1) + " Flap(s) deployed");
        System.out.println((breaks.getCurrentPosition() + 1) + " Break(s) pulled");
        System.out.println(currentPlayer + " goes First");
        System.out.println("Other Player, Please look away");
        System.out.println("Now, Role the Dice!");

        if (roundNumber == 6) {
            checkLastRoundStart();
            if(engine.fieldsFilled()){
            winCheck();
            }
        }

    }


    /*Checks if all the mandatory positions(Plane Angle and Engine) have dices*/
    public void checkconditionds() {
        if (!engine.fieldsFilled()) {
            gameOver = true;
        }
        if (!angle.fieldsFilled()) {
            gameOver = true;
        }

        if (!angle.issafeAngle()) {
            gameOver = true;
        }
    }

    /*Checks for collison*/
    public void checkplanescondition() {
        currentTrack = airport.getcurrtrack();
        if (currentTrack.isPlane()) {
            gameOver = true;
        }

        for (int i = 0; i < airport.getcurrpos(); i++) {
            if (airport.getATrack(i).isPlane()) {
                gameOver = true;
            }
        }

        if (roundNumber < 6) {
            if (airport.getcurrpos() > 6) {
                gameOver = true;
            }

        }
    }

    /*Checks for Plane angle*/

    public void checkorientationcondition() {
        if (!angle.issafeAngle()) {
            gameOver = true;
        }
    }


    public void nextRound() {

        roundBegin();
    }


    /*Checks if it is last round*/
    public void checkLastRoundStart() {
        if (airport.getcurrpos() != 6) {
            gameOver = true;
        }


    }
    /*Checks win condition*/

    public void winCheck() {
        currentTrack = airport.getcurrtrack();
        boolean flapsmarker = true;
        boolean breaksmarker = true;
        boolean wheelsmarker = true;
        boolean speedval = true;

        for (int i = 0; i < 4; i++) {
            if (!flaps.getAField(i).isSwitchActive()) {
                flapsmarker = false;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (!wheels.getAField(i).isSwitchActive()) {
                wheelsmarker = false;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (!breaks.getAField(i).isSwitchActive()) {
                breaksmarker = false;
            }
        }

        if (!(engine.getAField(0).getFieldDiceValue() + engine.getAField(1).getFieldDiceValue() < 6)) {
            speedval = false;
        }


        if (airport.getcurrpos() == 6 && angle.getAngle() == 0 && breaksmarker && wheelsmarker && flapsmarker && speedval) {
            System.out.println("you won the game");
            gameWon = true;
        } else {
            if (wincheckatend) {
                gameOver = true;
            }
        }


    }

    public void setLastCheck(){
        wincheckatend=true;
    }

}



/*
    public void pilotsTurn()
    {

        boolean success;                         //canPlaceDice() is returned into this
        int result, selectionDice, diceValue;
        pilot.makePilotValues();                //Pilot throws dices
        //dices = getDiceValues();
        System.out.println("First you will roll the dices than you will be give option to Change the dice with reroll and coffee." +
            "Then you will be asked to place dice on Mandatory Positions: Plane Angle and Engine, and then on the Other components");

        do
        {

            displayDice(dice);
            System.out.println("Select a Dice to be placed. Enter the index number 1, 2, 3 or 4");
            selectionDice = in.nextInt();
            //diceValue = dices[selectionDice-1];
            //pilot.Select_PilotDices(selectionDice - 1);
            //once the dice has been placed it cannot be used further, talk to Keshav


            System.out.println("Do you want to Make Coffee, Use Coffee or Reroll");
            System.out.println("1. Make Coffee");
            System.out.println("2. Use Coffee");
            System.out.println("3. Reroll");
            System.out.println("4. Move Forward");
            place = in.nextInt();

            switch (place):

            case 1:
                success = coffee.placeDiceOnField(coffeeFieldIndex, diceValue)
                if (success)
                {

                    System.out.println("Pilot placed " + diceValue + " on Coffee");
                    coffeeFieldIndex++;
                    System.out.println("Coffee is Ready!");
                    continue;
                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }


            case 2:
                if(coffee.hasActiveCoffeeSlot())
                {
                    System.out.println("Do you want to Increase or Decrease the Value (0 for Decrease and 1 for Increase)");
                    int x = in.nextInt();

                    if (x == 1)
                    {
                        result = coffee.useCoffee(diceValue, true);
                    }
                    else
                    {
                        result = coffee.useCoffee(diceValue, false);
                    }

                    if (result == -1) {
                        System.out.println("Invalid Move");
                        continue;
                    }
                    else
                    {

                        dices[selectionDice].setValue(result);
                        //ask Keshav to write a function in player class to change the DiceValue
                        //public void changeDice(int diceIndex, int result)
                        //{dice = diceValues.get(diceIndex);
                        // dice.setValue(result);}

                        //ask Johannes to unset a Coffee Field after player uses a Coffee
                        coffeeFieldIndex--;
                    }
                }
                else
                {
                    System.out.println("You do not have any Coffee Tokens");
                }
                continue;


            case 3:

                if(0 < reroll)
                {
                    System.out.println("How many Dice do you want to reroll?");
                    int size = nextInt();
                    ArrayList<Integer> indices = new ArrayList<>(size);
                    System.out.println("Enter the indices(1-4) of Dice to be rerolled");
                    int input;

                    for(int i=0; i<size; i++)
                    {
                        input = in.nextInt();
                        indices.add(input-1);

                    }
                    pilot.RerollState(indices);

                    //ask Keshav about further reroll functionality
                }


            default:
                System.out.println("Invalid Input!");

        }while(place!=4)

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Mandatory Components");
        do
        {
            displayDice(dice);
            System.out.println("Select a Dice to be placed. Enter the index number 1, 2, 3 or 4");
            selectionDice = in.nextInt();
            pilot.Select_PilotDices(selctionDice - 1);
            //how to fetch dice value from Player class, ask Keshav

            System.out.println("Where do you want to place the dice: ");
            System.out.println("1. Angle Orientation");
            System.out.println("2. Engine");
            System.out.println("You can only move forward, when you have placed Dice on both of the Components");
            place = in.nextInt();

            switch(place):

            case 1:
                success = angle.placeDice(0, diceValue, PILOT);
                if(success)
                {
                    System.out.println("Pilot has placed " + diceValue + " on Angle-Orientation");
                    if((roundNumber+1) == round.length)
                    {
                        AngleLastRound();
                    }
                    continue;
                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }


            case 2:
                success = engine.placeDice(0, diceValue, PILOT);

                if(success && (roundNumber+1 == round.length)) //Used because Engine class has a lastround Function
                {
                    System.out.println("Pilot has placed " + diceValue + " on Engine");
                    System.out.println("Speed is suitable for landing");
                    //ask Johannes to add Speed = 0 in if(isLastRound()) or do it yourself like AngleLastRound
                    continue;
                }

                else if(success)
                {
                    System.out.println("Pilot has placed " + diceValue + " on Engine");
                    if(airport.advanceTrack(trackNumber, engine.getSpeed()))
                    {
                        System.out.println("Advance Clear!");
                        continue;
                    }
                    else
                    {
                        System.out.println("A Collision Occured");
                        endGame();
                    }
                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }

            default:
                System.out.println("Invalid Input!");

        }while(angleField[0].getFieldDiceValue() != null && engineField[0].getFieldDiceValue() != null)


        System.out.println("--------------------------------------------------------------------");
        System.out.println("Further Components");
        System.out.println("1. Wheels");
        System.out.println("2. Breaks");
        System.out.println("3. Radio");
        System.out.println("4. Done putting the Dices");
        place = in.nextInt();


        switch(place):


        do {


            case 1:
                System.out.println("Enter the number(1,2,3) of field(from top to bottom) on which you want to place the Dice");
                int fieldIndex = in.nextInt();

                success = wheels.placeDice(fieldIndex - 1, diceValue, PILOT);
                if (success)
                {
                    System.out.println("Pilot has placed " + diceValue + " on Wheel number " + fieldIndex);
                    continue;
                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }


            case 2:
                System.out.println("Breaks will be applied in a Sequence, with a specific Value of Dice");
                if(breaks.getCurrentPosition() == 0)
                {
                    fieldIndex = 0;
                }
                else if(breaks.getCurrentPosition() == 1)
                {
                    fieldIndex = 1;
                }
                else if(breaks.getCurrentPosition() == 2)
                {
                    fieldIndex = 2;
                }
                success = breaks.placeDice(fieldIndex, diceValue, PILOT)


            case 3:
                success = radio.placeDice(0, diceValue, PILOT, nearestPlane);
                if (success)
                {
                    System.out.println("One Plane has been cleared");
                    continue;
                }
                else
                {
                    System.out.println("Invalid Move");
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }

            default:
                System.out.println("Invalid Input!");

        }while(place != 4)

        System.out.println("Pilot's has Played his Part");


    }


    public void copilotsTurn()
    {

        boolean success;
        int success, result, selectionDice;
        pilot.makePilotValues();
        System.out.println("First you will roll the dices than you will be give option to Change the dice with reroll and coffee." +
            "Then you will be asked to place dice on Mandatory Positions: Plane Angle and Engine, and then on the Other components");

        do
        {
            displayDice(dice);
            System.out.println("Select a Dice to be placed. Enter the index number 1, 2, 3 or 4");
            selectionDice = in.nextInt();
            pilot.Select_PilotDices(selctionDice - 1);
            //how to fetch dice value from Player class, ask Keshav


            System.out.println("Do you want to Make Coffee, Use Coffee or Reroll");
            System.out.println("1. Make Coffee");
            System.out.println("2. Use Coffee");
            System.out.println("3. Reroll");
            System.out.println("4. Move Forward");
            place = in.nextInt();

            switch (place):

            case 1:
                success = coffee.placeDiceOnField(coffeeFieldIndex, diceValue)
                if (success)
                {
                    System.out.println("CoPilot placed " + diceValue + " on Coffee");
                    coffeeFieldIndex++;
                    System.out.println("Coffee is Ready!");
                    continue;
                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }


            case 2:
                if(coffee.hasActiveCoffeeSlot())
                {
                    System.out.println("Do you want to Increase or Decrease the Value (0 for Decrease and 1 for Increase)");
                    int x = in.nextInt();

                    if (x == 1)
                    {
                        result = coffee.useCoffee(diceValue, true);
                    }
                    else
                    {
                        result = coffee.useCoffee(diceValue, false);
                    }

                    if (result == -1) {
                        System.out.println("Invalid Move");
                        continue;
                    }
                    else
                    {
                        //ask Keshav to write a function in player class to change the DiceValue
                        coffeeFieldIndex--;
                    }
                }
                else
                {
                    System.out.println("You do not have any Coffee Tokens");
                }
                continue;

            case 3:
                System.out.println("Select the dice to Reroll");


        }while(place!=4)


        System.out.println("--------------------------------------------------------------------");
        System.out.println("Mandatory Components");
        do
        {

            displayDice(dice);
            System.out.println("Select a Dice to be placed. Enter the index number 1, 2, 3 or 4");
            selectionDice = in.nextInt();
            pilot.Select_PilotDices(selctionDice - 1);
            //how to fetch dice value from Player class, ask Keshav

            System.out.println("Where do you want to place the dice: ");
            System.out.println("1. Angle Orientation");
            System.out.println("2. Engine");
            System.out.println("You can only move forward, when you have placed Dice on both of the Components");
            place = in.nextInt();

            switch(place):

            case 1:
                success = angle.placeDice(1, diceValue, COPILOT);
                if(success)
                {
                    System.out.println("Copilot has placed " + diceValue + " on Angle-Orientation");
                    if((roundNumber+1) == round.length)
                    {
                        AngleLastRound();
                    }
                    continue;

                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }


            case 2:
                success = engine.placeDice(!, diceValue, COPILOT);

                if(success && (roundNumber+1 == round.length))
                {
                    System.out.println("Copilot has placed " + diceValue + " on Engine");
                    System.out.println("Speed is suitable for landing");
                    continue;
                }

                else if(success)
                {
                    System.out.println("Copilot has placed " + diceValue + " on Engine");
                    if(airport.advanceTrack(trackNumber, engine.getSpeed()))
                    {
                        System.out.println("Advance Clear!");
                        continue;
                    }
                    else
                    {
                        System.out.println("A Collision Occured");
                        endGame();
                    }
                }
                else
                {
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }

            default:
                System.out.println("Invalid Input!");

        }while(angleField[1].getFieldDiceValue() != null && engineField[1].getFieldDiceValue() != null)



        System.out.println("--------------------------------------------------------------------");
        System.out.println("Further Components");
        do
        {
            System.out.println("1. Flaps");
            System.out.println("2. Radio");
            System.out.println("3. Done putting the Dices");
            place = in.nextInt();


            switch(place):
            case 1:
                System.out.println("Flaps are to be deployed in sequence with specific value");

                int fieldIndex = flaps.getCurrentPosition();

                success = placeDice(fieldIndex, diceValue, COPILOT)

                if(success)
                {
                    System.out.println("Copilot has placed a " + diceValue + " on Flap number " + (fieldIndex+1));

                }
                else
                {
                    System.out.println("Invalid Move!");
                    continue;
                }



            case 2:

                if(radio.isOccupied(1))
                {
                    success = radio.placeDice(1, diceValue, COPILOT, nearestPlane);

                }

                else if(radio.isOccupied(2))
                {
                    success = radio.placeDice(2, diceValue, COPILOT, nearestPlane);
                }

                if(success)
                {
                    System.out.println("One Plane has been cleared");
                    continue;
                }
                else
                {
                    System.out.println("Invalid Move");
                    System.out.println("Place is already Occupied, Choose another Component/Field");
                    continue;
                }

            default:
                System.out.println("Invalid Input!");

        }while(place != 3)

        System.out.println("Copilot has Played his Part");


    }
    public void AngleLastRound()
    {
        if(angle.getAngle == 0)
        {
            System.out.println("Plane Angle is Suitable for Landing");
        }
        else
        {
            endGame();
        }
    }

    public boolean lastRoundCheck()
    {
        boolean angleCheck, engineCheck, breaksCheck, wheelsCheck, flapsCheck, trackCheck, touchdownCheck;
        angleCheck = angle.getAngle() == 0;
        wheelsCheck = wheels.getCurrentPosition() == 2;
        flapsCheck = flaps.getCurrentPosition() == 3;
        breaksCheck = breaks.getCurrentPosition = 2;
        trackCheck = currentTrack.atAirport();
        touchDownCheck = currentRound.getTouchDown();

        int breakStrength = breaks.getCurrentPosition(), sumofDice = engineField[0].getFieldDiceValue() + engineField[1].getFieldDiceValue();

        if(breakStrength == 0)
        {
            engineCheck = sumofDice < 2;
        }
        else if(breakStrength == 1)
        {
            engineCheck = sumofDice < 4;
        }
        else if(breakStrength == 2)
        {
            engineCheck = sumofDice < 6;
        }

        return angleCheck && engineCheck && wheelsCheck && flapsCheck && breaksCheck && trackCheck && touchdownCheck;
    }
    public void changeTurn()
    {
        if(currentPlayer == PILOT)
        {
            currentPlayer = COPILOT;
        }
        else
        {
            currentPlayer = PILOT;
        }
    }

    public void displayDice(ArrayList<Integer> dice)
    {
        System.out.println("Dices are:");
        for(int i=0; i<4;i++)
        {
            System.out.println(dice[i]);
        }
    }

    public void endGame()
    {
        System.out.println("Unfortunately, You Lost the Game. Better Luck Next Time!");
    }



}
*/
