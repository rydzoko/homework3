package MiniJavaGamesProject;

import java.util.Scanner;

public class MazeExplorer {
    //making it today and now!!!!!!!
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mazeInt = {
        {8,8,8,8,8,8,8,8,8,8},
        {8,1,0,0,8,0,0,0,0,8},
        {8,8,8,0,8,0,8,8,0,8},
        {8,0,0,0,8,0,8,0,0,8},
        {8,0,8,0,0,0,8,0,2,8},
        {8,8,8,8,8,8,8,8,8,8}
    };

    boolean foundWayOut = false;
    int moveCoun=0;
    // int player = 1, exit = 2, wall = 8, air=0;
    String userMove = "";

    int rows=mazeInt.length, cols = mazeInt[0].length;
    char[][] mazeChar = new char[rows][cols];
    //int[][] playerPosAndCheck = new int[rows][cols];
    int playerPosX = 1, playerPosY = 1;
    int exitPosX = 8, exitPosY = 4;
    //playerPosAndCheck[playerPosX][playerPosY] = 1;


    
    // for (int i =0; i<playerPosAndCheck.length;i++) {
    //     for (int j = 0; j<playerPosAndCheck[0].length;j++) {
    //         if (mazeInt[i][j]==1) {
                
    //         }
    //     }
    // }
    for (int i =0; i<mazeInt.length; i++) {
        for (int j = 0; j<mazeInt[0].length; j++){
            
            
        }
    }
    
    System.out.println("Welcome to the 'Maze-Explorer! A 2d game where you have to find your way out.'");
    System.out.println("Rules and Info: \n1. You can type 'right', 'left', 'up', or 'down' to move the player.\n2. You cannot pass through a wall, even if you try, your player wont move, and a move error message appears");
    System.out.println("3. Remember these: '#' is for walls, ' ' (whitespace) is for the air, 'P' is you, 'E' is the goal you have to reach");



    nowLoop: //to loop the game until the player reaches the exit or exits manually
    for (;!foundWayOut;){
        System.out.println("Move count: "+moveCoun);
        System.out.println();
        for (int i = 0; i<mazeInt.length; i++) {
            for (int j = 0; j<mazeInt[0].length;j++) {
                if (mazeInt[i][j]==8){
                    mazeChar[i][j] = '#';
                } else if (mazeInt[i][j]==1){
                    mazeChar[i][j]='P';
                } else if (mazeInt[i][j]==0) {
                    mazeChar[i][j] ='.';
                } else {
                    mazeChar[i][j] = 'E';
                }
                System.out.print(mazeChar[i][j]);
            }
            System.out.println();
        }
        System.out.println();


        thenLoop: // to loop after the incorrect inputs
        for (;;) {        
            System.out.print("Enter your move (right,left,up,down or exit): ");
            userMove = sc.next();//using next instead of nextln to ensure that only one word and no spaces witll be read
            if (userMove.equalsIgnoreCase("right")) {
                
                if (mazeInt[playerPosY][playerPosX+1]==8) {
                    System.out.println("You cannot go there!");
                    break thenLoop;
                } else if (mazeInt[playerPosY][playerPosX+1]==0 || mazeInt[playerPosY][playerPosX+1]==2) {
                    System.out.println("Moved one cell to the right!");
                    mazeInt[playerPosY][playerPosX+1] = 1;
                    mazeInt[playerPosY][playerPosX]=0;
                    playerPosX++; moveCoun++;

                }
                break thenLoop;
            } else if (userMove.equalsIgnoreCase("left")) {
                
                if (mazeInt[playerPosY][playerPosX-1]==8) {
                    System.out.println("You cannot go there!");
                    break thenLoop;
                } else if (mazeInt[playerPosY][playerPosX-1]==0 || mazeInt[playerPosY][playerPosX-1]==2) {
                    System.out.println("Moved one cell to the left!");
                    mazeInt[playerPosY][playerPosX-1] = 1;
                    mazeInt[playerPosY][playerPosX]=0;
                    playerPosX--; moveCoun++;

                }
                break thenLoop;
            } else if (userMove.equalsIgnoreCase("up")) {
                
                if (mazeInt[playerPosY-1][playerPosX]==8) {
                    System.out.println("You cannot go there!");
                    break thenLoop;
                } else if (mazeInt[playerPosY-1][playerPosX]==0 || mazeInt[playerPosY-1][playerPosX]==2) {
                    System.out.println("Moved one cell up!");
                    mazeInt[playerPosY-1][playerPosX] = 1;
                    mazeInt[playerPosY][playerPosX]=0;
                    playerPosY--; moveCoun++;

                }
                break thenLoop;
            } else if (userMove.equalsIgnoreCase("down")) {
                
                if (mazeInt[playerPosY+1][playerPosX]==8) {
                    System.out.println("You cannot go there!");
                    break thenLoop;
                } else if (mazeInt[playerPosY+1][playerPosX]==0 || mazeInt[playerPosY+1][playerPosX]==2) {
                    System.out.println("Moved one cell down!");
                    mazeInt[playerPosY+1][playerPosX] = 1;
                    mazeInt[playerPosY][playerPosX]=0;
                    playerPosY++; moveCoun++;
                }
                break thenLoop;
            } else if (userMove.equalsIgnoreCase("exit")) {
                foundWayOut=false;
                break nowLoop;
            }  else {
                System.out.println("Invalid input!");
                break thenLoop;
            }
        }
        
        if (playerPosX==exitPosX && playerPosY==exitPosY) {
            foundWayOut=true;
        }
        

    }

    if (foundWayOut) {
        System.out.println("\n\n------------Congrats! You found your way out!------------");
        System.out.println("Move count: "+moveCoun);
        System.out.println("---------------------------------------------------------");
    } else {

        System.out.println("\n\n-----------You left the game before reaching the exit -----------");
        System.out.println("You could make it till the end, but instead you chose leaving....");
        System.out.println("Move count: "+moveCoun);
        System.out.println("---------------------------------------------------------");
    }
    
    




    sc.close();
    
    }
}
