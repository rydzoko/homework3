package MiniJavaGamesProject;

import java.util.Random;
import java.util.Scanner;


public class Battleship {
    //another idea to get it right as soon as possible!

public static void main(String[] args) {

    //note it!!!! the current verion is not yeat fully ready, though it's already playable, and foundations of it works
    Random rand = new Random();
    Scanner sc = new Scanner(System.in);

    // String userInputStr = "";
    int userInputIntX = 0, userInputIntY=0, botInputIntX=0, botInputIntY=0;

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
        {8,8,8,8,8,8,8,8,8,8},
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

    
    int userShipAmo=0, botShipAmo=0;
    // boolean invalidInput = false;
    
    
    // char[][] charUserShipArea = new char[intUserShipArea.length][intUserShipArea[0].length];
    // char[][] charBotShipArea = new char[intBotShipArea.length][intUserShipArea[0].length];

    System.out.println("PRESENTING BATTLESHIP!\nA game where you need to place your ships and compete with another player (bot) on shooting all their ships");
    System.out.println("Rules & Info: \n1. Type x axis (1-9) first, then y axis (A-I), each input should be valid and correspond to what is asked.Incorrect inputs are rejected");
    System.out.println("2. At the beginning, you are going to choose where to place your 3, one-cell ships, the game starts as soon you end with placing them\n");
    int l =0;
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
            System.out.println("\nTake a look at where you placed it!\n");
            for (int j=0;j<intUserShipArea.length; j++) {
                for (int k = 0;k<intUserShipArea[0].length; k++ ) {
                    if (intUserShipArea[j][k]==1) {
                        System.out.print(" ");
                    } else if (intUserShipArea[j][k]==8){
                        System.out.print("#");
                    } else if (intUserShipArea[j][k]==0) {
                        System.out.print("~");
                    } else if (intUserShipArea[j][k]==5) {
                        System.out.print("S");
                        userShipAmo++;

                    }
                }
                System.out.println();
            }

        }
        if (l ==3){
            break;
        }
    }
    
    



    int i =0;
    for (;;) {//an initialization where the bot's random ship will be set
        anotherpoint:
        for (; i<3;i++) {
            botInputIntX = (rand.nextInt(9)+1);
            botInputIntY = (rand.nextInt(9)+1);
            
            if (intBotShipArea[botInputIntY][botInputIntX]==5) {
                break anotherpoint;
            } else {
                intBotShipArea[botInputIntY][botInputIntX]=5;
                botShipAmo++;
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
    System.out.println("Your turn is the first\n");
    



    
    for (;userShipAmo>0 || botShipAmo>0;) {
        System.out.println("Your area: ");
        for (int a =0;a<intUserShipArea.length; a++) {
            for (int b = 0 ; b<intUserShipArea[0].length;b++) {
                if (intUserShipArea[a][b]==1) {
                        System.out.print(" ");
                    } else if (intUserShipArea[a][b]==8){
                        System.out.print("#");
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
        System.out.println("Computer's area:");
        for (int a =0;a<intBotShipArea.length; a++) {
            for (int b = 0 ; b<intBotShipArea[0].length;b++) {
                if (intBotShipArea[a][b]==1) {
                        System.out.print(" ");
                    } else if (intBotShipArea[a][b]==8){
                        System.out.print("#");
                    } else if (intBotShipArea[a][b]==0) {
                        System.out.print("~");
                    } else if (intBotShipArea[a][b]==5) {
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
            while (true) {


            while (true) {
            System.out.print("Enter a number to shoot from X Axis");
            userInputIntX = sc.nextInt();
            if (userInputIntX<=0 || userInputIntX >9) {
                System.out.println("\nInvalid input (range from 1 to 9), retry!\n");
            } else {
                break;
            }
        }
            while (true) {
            System.out.print("Enter a number to shoot from Y Axis");
            userInputIntY = sc.nextInt();
            if ((userInputIntY<=0 || userInputIntY >9)) {
                System.out.println("\nInvalid input (range from 1 to 9), retry!");
            } else {
                break; 
            }
        }

        if (intBotShipArea[userInputIntY][userInputIntX]==6 || intBotShipArea[userInputIntY][userInputIntX]==9) {
            System.out.println("\nThe point of the target was already shot, retry with another one!");
        } else {
            break oke;
        }

    }

            if (intBotShipArea[userInputIntY][userInputIntX]==5 ) {
                System.out.println("\nYou hit one ship on Bot's side!\n");
                intBotShipArea[userInputIntY][userInputIntX] = 9;
                botShipAmo--;
            } else if (intBotShipArea[userInputIntY][userInputIntX]==0) {
                System.out.println("\nYou missed your shot!\n");
                intBotShipArea[userInputIntY][userInputIntX] =6;
            }

            while (true) {
                botInputIntX = (rand.nextInt(9)+1);
                botInputIntY = (rand.nextInt(9)+1);

                if (intUserShipArea[botInputIntY][botInputIntX]==6 || intUserShipArea[botInputIntY][botInputIntX]==9) {
                    continue;
                } else {
                    break;
                }
            }
            if (intUserShipArea[botInputIntY][botInputIntX]==5) {
                System.out.println("\nBot shot one of your ships!\n");
                intUserShipArea[botInputIntY][botInputIntX]=9;
                userShipAmo--;
            } else if (intUserShipArea[botInputIntY][botInputIntX]==0) {
                System.out.println("\nBot missed!\n");
                intUserShipArea[botInputIntY][botInputIntX]=6;
            }
        }



         sc.close();
    }    
        
}