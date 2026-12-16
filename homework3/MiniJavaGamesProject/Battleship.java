package MiniJavaGamesProject;

import java.util.Random;
import java.util.Scanner;


public class Battleship {
    //another idea to get it right as soon as possible!

public static void main(String[] args) {

    //note it!!!! the current verion is not yeat fully ready, though it's already playable, and foundations of it works as intended

    // p.s: discard the previous note, everything now should work normally!!!!!
    Random rand = new Random();
    Scanner sc = new Scanner(System.in);

    // String userInputStr = "";
    int userInputIntX = 0, userInputIntY=0, botInputIntX=0, botInputIntY=0;
    int numberInc =0;

    // int userShipCoun = 0;
    int[][] intUserShipArea = {
        {1,8,8,8,8,8,8,8,8,8},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0}
    }; //for noting: 8 is for numbers and alphabetic letters to be placed, 0 is sea, 1 on the top left is nothing, 5 is for ships, 6 means there was a shot, but no hit, 9 is a hit
    int[][] intBotShipArea = {
        {1,8,8,8,8,8,8,8,8,8},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0},
        {8,0,0,0,0,0,0,0,0,0}
    };

    
    int userShipAmo=3, botShipAmo=3;
    // boolean invalidInput = false;
    boolean userWon = false;
    
    
    // char[][] charUserShipArea = new char[intUserShipArea.length][intUserShipArea[0].length];
    // char[][] charBotShipArea = new char[intBotShipArea.length][intUserShipArea[0].length];

    //
    System.out.println("PRESENTING BATTLESHIP!\nA game where you need to place your ships and compete with another player (bot) on shooting all their ships");
    System.out.println("Rules & Info: \n1. Type x axis (1-9) first, then y axis (A-I), each input should be valid and correspond to what is asked.Incorrect inputs are rejected");
    System.out.println("2. At the beginning, you are going to choose where to place your 3, one-cell ships, the game starts as soon you end with placing them\n");
    int l =0; // it's for the following for area, to make sure that when it breaks, the l value will stay the same
    for (;;){
        something:
        for (;l<3;l++) {

            System.out.print("Enter your "+l+" ship for X axis: ");
            userInputIntX = sc.nextInt();
            if (userInputIntX <=0 || userInputIntX > 9) {
                System.out.println("Out of bounds: your number goes beyond what is asked (range from 1 to 9)");
                break something;
            }
            System.out.print("Enter your "+l+" ship for Y axis: ");
            userInputIntY = sc.nextInt();
            if (userInputIntY <=0 || userInputIntY > 9) {
                System.out.println("Out of bounds: your number goes beyond what is asked (range from 1 to 9)");
                break something;
            }

            if (intUserShipArea[userInputIntY][userInputIntX]==5) {
                System.out.println("\nNope, you cannot place your ship in the same spot twice.");
                System.out.println("Retry with the first axis again\n");

                break something;
            } else {
                intUserShipArea[userInputIntY][userInputIntX] = 5;
            }
            System.out.println("\nTake a look at where you placed it!\n"); //optionally added a feature to show a player where exactly did they put it
            for (int j=0;j<intUserShipArea.length; j++) { //i called this portion as "translator"
                for (int k = 0;k<intUserShipArea[0].length; k++ ) {
                    if (intUserShipArea[j][k]==1) {
                        System.out.print(" ");
                    } else if (intUserShipArea[j][k]==8){
                        if (numberInc==9) numberInc=0;
                        numberInc++;
                        System.out.print(numberInc);
                    } else if (intUserShipArea[j][k]==0) {
                        System.out.print("~");
                    } else if (intUserShipArea[j][k]==5) {
                        System.out.print("S");
                        

                    }
                }
                System.out.println();
            }

        }
        if (l ==userShipAmo){ //loop until three ships are placed
            break;
        }
    }
    

    int i =0;
    for (;;) {//an initialization where the bot's random ship will be set
        anotherpoint:
        for (; i<botShipAmo;i++) { //the amount of ship on the computer's side is also 3
            botInputIntX = (rand.nextInt(9)+1);
            botInputIntY = (rand.nextInt(9)+1);
            
            if (intBotShipArea[botInputIntY][botInputIntX]==5) {
                break anotherpoint;
            } else {
                intBotShipArea[botInputIntY][botInputIntX]=5;
                
            }

            // for (int j=0;j<intBotShipArea.length; j++) {
            //     for (int k = 0;k<intBotShipArea[0].length; k++ ) {
            //         if (intBotShipArea[j][k]==1) {
            //             System.out.print(" ");
            //         } else if (intBotShipArea[j][k]==8){
            //             System.out.print("#");
            //         } else if (intBotShipArea[j][k]==0) {
            //             System.out.print("~");
            //         } else if (intBotShipArea[j][k]==5) {
            //             System.out.print("S");
            //         }
            //     }
            //     System.out.println();
            // }


        }
        
        if (i==3) {
            break;
        }
    }


    System.out.println("Starting the game now!");
    System.out.println("Your turn is the first\n");//starting point after finishing with placing ships
    

    numberInc=0;
    //for displaying both user's and computer's screen while preserving the ships visibility on the bot's side not shown
    startinghere:
    for (;;) {
        System.out.println("Your area: ");
        for (int a =0;a<intUserShipArea.length; a++) {
            for (int b = 0 ; b<intUserShipArea[0].length;b++) { //translator
                if (intUserShipArea[a][b]==1) {
                        System.out.print(" ");
                    } else if (intUserShipArea[a][b]==8){
                        if (numberInc==9) numberInc=0;
                        numberInc++;
                        System.out.print(numberInc);
                    } else if (intUserShipArea[a][b]==0) {
                        System.out.print("~");
                    } else if (intUserShipArea[a][b]==5) {
                        System.out.print("S");
                    }else if (intUserShipArea[a][b]==6) {
                        System.out.print("O");
                    } else if (intUserShipArea[a][b]==9) {
                        System.out.print("X");
                    }
            }
            System.out.println();
        }
        numberInc=0;
        System.out.println("Computer's area:");
        for (int a =0;a<intBotShipArea.length; a++) {
            for (int b = 0 ; b<intBotShipArea[0].length;b++) { //also a translator
                if (intBotShipArea[a][b]==1) {
                        System.out.print(" ");
                    } else if (intBotShipArea[a][b]==8){
                        if (numberInc==9) numberInc=0;
                        numberInc++;
                        System.out.print(numberInc);
                    } else if (intBotShipArea[a][b]==0) {
                        System.out.print("~");
                    } else if (intBotShipArea[a][b]==5) { //here even if it finds 5, it will still output a sea cell
                        System.out.print("~");
                    }else if (intBotShipArea[a][b]==6) {
                        System.out.print("O");
                    } else if (intBotShipArea[a][b]==9) {
                        System.out.print("X");
                    }
            }
            System.out.println();
        }

        
            oke:
            while (true) {//starting to shooot from here, user's side


            while (true) {
            System.out.print("Enter a number to shoot from X Axis: ");
            userInputIntX = sc.nextInt();
            if (userInputIntX<=0 || userInputIntX >9) {
                System.out.println("\nInvalid input (range from 1 to 9), retry!\n"); //validating an input
            } else {
                break;
            }
        }
            while (true) {
            System.out.print("Enter a number to shoot from Y Axis: ");
            userInputIntY = sc.nextInt();
            if ((userInputIntY<=0 || userInputIntY >9)) {
                System.out.println("\nInvalid input (range from 1 to 9), retry!");//here as well
            } else {
                break; 
            }
        }

        if (intBotShipArea[userInputIntY][userInputIntX]==6 || intBotShipArea[userInputIntY][userInputIntX]==9) { //if it finds out that a selected area was already used, it will discard it, and ask user to repeat the input
            System.out.println("\nThe point of the target place was already shot, retry with another one!");
        } else {
            break oke;
        }

    }
            if (intBotShipArea[userInputIntY][userInputIntX]==5 ) {//notifying user and changing the value when they hit 
                System.out.println("\nYou hit one ship on Bot's side!\n");  
                intBotShipArea[userInputIntY][userInputIntX] = 9;
                botShipAmo--;
                if (botShipAmo==0) {
                    userWon=true;
                    break startinghere;
                }
            } else if (intBotShipArea[userInputIntY][userInputIntX]==0) { //the same thing, but here user missed the shot
                System.out.println("\nYou missed your shot!\n");
                intBotShipArea[userInputIntY][userInputIntX] =6;
            }

            while (true) { //starting the bot's turn on shooting
                botInputIntX = (rand.nextInt(9)+1);
                botInputIntY = (rand.nextInt(9)+1);

                if (intUserShipArea[botInputIntY][botInputIntX]==6 || intUserShipArea[botInputIntY][botInputIntX]==9) { //repeats the random number selections until it find one free
                    continue;
                } else {
                    break;
                }
            }
            if (intUserShipArea[botInputIntY][botInputIntX]==5) { //the same thing, notifying whether the bot hit or not
                System.out.println("\nBot shot one of your ships!\n");
                intUserShipArea[botInputIntY][botInputIntX]=9;
                userShipAmo--;
                if (userShipAmo==0) {
                    userWon=false;
                    break startinghere;
                }
            } else if (intUserShipArea[botInputIntY][botInputIntX]==0) {
                System.out.println("\nBot missed!\n");
                intUserShipArea[botInputIntY][botInputIntX]=6;
            }
            //repeating until either bot's amount of ship of user's get to 0
        }
        if (userWon) {
            System.out.println("YAY! You won against a bot! here is you gift: ");
            System.out.println("    .-'\"'-.\n" + //
                                "   / #     \\\n" + //
                                "  : #       :  .-'\"'-.\n" + //
                                "   \\       /  / #     \\\n" + //
                                "    \\     /  : #       :\n" + //
                                "     `'q'`    \\       /\n" + //
                                "       (       \\     /\n" + //
                                "        )       `'p'`\n" + //
                                "       (          )\n" + //
                                "        )        (\n" + //
                                "                  )");
            System.out.println("----------------------------------------------");
            
        } else {
            System.out.println("You lost against a random bot putting its decisions absurdly! What a shame!");
            System.out.println("----------------------------------------------------------------------------");
        }
         sc.close();
    }    
        
}