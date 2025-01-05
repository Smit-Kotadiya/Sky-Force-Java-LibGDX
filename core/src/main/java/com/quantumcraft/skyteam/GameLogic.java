package com.quantumcraft.skyteam;
import java.util.Scanner;
public class GameLogic {

    GameLogic()
    {

        //Board board = new Board();

        Airport airport = new Airport();
        ApproachTrack[] track = airport.getApproach();
        Round[] round = new Round[7];
        PlaneAngle angle = new PlaneAngle();
        Engine engine = new Engine();
        Breaks breaks = new Breaks();
        Wheels wheels = new Wheels();
        Flaps flaps = new Flaps();
        Radio radio = new Radio();
        Coffee coffee = new Coffee();
        Pilot pilot = new Pilot();
        Copilot copilot = new Copilot();
        ArrayList<Integer> dices = new ArrayList<>();

        for (int i = 0; i < 7; i++)
        {
            round[i] = new Round();
        }

        round[0].setRound(6000, PILOT, true, false);
        round[1].setRound(5000, COPILOT, false, false);
        round[2].setRound(4000, PILOT, true, false);
        round[3].setRound(3000, PILOT, false, false);
        round[4].setRound(2000, PILOT, true, false);
        round[5].setRound(1000, COPILOT, false, false);
        round[6].setRound(0, PILOT, false, true);

        int roundNumber = -1, reroll = 0, trackNumber = 0, coffeeFieldIndex = 0;
        boolean pilotCheck, copilotCheck;

        ApproachTrack currentTrack = track[trackNumber];
        Round currentRound = round[0];
        ApproachTrack nearestPlane = getNearestPlane();
        Role currentPlayer;
        Field[] engineField = getFields();
        Field[] angleField = getFields();
        Scanner in = new Scanner(System.in);

        startGame();
    }

    public void startGame()
    {
        System.out.println("You have 30 seconds to decide for selecting your Roles: Pilot or Copilot");
        Thread.sleep(30_000);
        roundBegin();
    }

    public void roundBegin()
    {
        //pilotCheck = null, copilotCheck = null;
        currentRound = round[++roundNumber]; //changes round(height)


        if(currentRound.getReroll()) //checks for reroll token with new round
        {
            reroll++;
        }

        //Show Current Status
        System.out.println("The Board is ready, now " + currentPlayer + " goes first" );
        System.out.println("Current Status: ");
        System.out.println("Plane is at " + currentRound.getHeight() + " meters of Height");
        System.out.println(airport.getDistancetoNearestPlane(roundNumber));
        System.out.println("Plane Angle is " + angle.getAngle() + " degrees(Hint: The Angle should stay between -30 to 30 degrees");
        System.out.println("You have " + reroll + " reroll Tokens");
        System.out.println((wheels.getCurrentPosition() + 1) + " Wheel(s) deployed");
        System.out.println((flaps.getCurrentPosition() + 1 ) + " Flap(s) deployed");
        System.out.println((breaks.getCurrentPosition() + 1) + " Break(s) pulled");
        System.out.println("You have " + (coffeeFieldIndex+1) + " available");



        currentPlayer = currentRound.getCurrentPlayer(); //how is playing right now
        System.out.println(currentPlayer + " goes First");
        System.out.println("Other Player, Please look away");
        System.out.println("Now, Role the Dice!");

        for(int i=0; i<2;i++)                         //Both gets Chance
        {
            if(currentPlayer == PILOT)
            {
                pilotsTurn();
            }
            else
            {
                copilotsTurn();
            }
            changeTurn();
        }
        trackNumber += engine.getSpeed();
        currentTrack = track[trackNumber];         //gets Near to airport, declared here because diceValue of both the player is needed

        if(roundNumber == round.length()-1)        //checks if it is last Round
        {
            if(lastRoundCheck())
            {
                System.out.println("Last Round Ended");
                System.out.println("Congratulations, Plane Landed Safely, You won the Game!!!"); //Winning the Game
            }
        }
        else
        {
            nextRound();                          //Clears dice Value from fields like Angle, Engine and Radio
        }
    }

    public void nextRound()
    {
        for(int i=0; i<2; i++)
        {
            angleField[i].unsetFieldDiceValue();
            engineField[i].unsetFieldDiceValue();
        }
        radio.unsetRadio();
        roundBegin();
    }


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
