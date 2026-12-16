package MiniJavaGamesProject;

import java.util.Random;
import java.util.Scanner;

public class GuessaWord {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        Random rand = new Random();

        String userInput;
        char userInputChar = ' '; // a space saved as char  ' ' is a temporary space to initialize the variable

        String[] guessWord = {"PSYCHOLOGY", "QUESTIONABLE", "ABSURDISM", "CINNAMON", "INABILITY", "quarantine", "Labyrinth", "Silhouette", "java"}; 
        int randWordNum = rand.nextInt(guessWord.length);
        String randomWord="";
        randomWord = guessWord[randWordNum].toUpperCase();
        char[] eachLetters = randomWord.toUpperCase().toCharArray(); // to separate all letters and make each as char
        char[] unrevWord = new char[randomWord.length()];
        for (int i = 0; i<randomWord.length(); i++) {
            unrevWord[i] = '_';    
        }
        String blackList= "";

        boolean guessedLetter = false;
        boolean guessedWord = false;
        int att = 15;
        int underscoresAmo = unrevWord.length;

        String usedLetters = "";
        double overScore = 0;


        System.out.println("Welcome to the 'Guess-a-Word' game!\nPlease follow the rules below before starting.");
        System.out.println("\n1. Use only one letter or one word, nothing more (numbers or other characters are not allowed)\n2. Entering either a letter or a word is up to you, one letter is considered as a letter while more than it as a word\n");



        startingpoint:
        for (;att>0; ) {
            underscoresAmo = unrevWord.length;
            //to reset the user guessed letter for the next run
            guessedLetter = false;
            System.out.println("Used letters: "+usedLetters);
            System.out.println("Attemts left: "+att);
            System.out.println("Current score: "+overScore+"\n");
            

            //to check whether the word is already guessed or not
            for (int i =0; i<unrevWord.length;i++) {
                if (unrevWord[i]!='_') {
                    underscoresAmo--;
                }
            }

            if (underscoresAmo==0) {
                guessedWord=true;
                break startingpoint;
            }
            anotherthing:
            for (;;){
                for (int i =0; i<randomWord.length(); i++){
                    System.out.print(unrevWord[i]+" ");
                }
                
                System.out.print("\n\nEnter a letter/word (whitespaces or characters after them are ignored): ");
                userInput = sc.next();


                //checking which type ofa guess the user input is, one letter means a single character guess, more than one, a word guess


                if (userInput.length()==1 && userInput.matches("[a-zA-Z]")) {//that a-za-z ensures that the user input is within the range of an english alphabet

                    //checking if a letter guess in this blacklist
                    if (blackList.toUpperCase().contains(userInput.toUpperCase())) {
                        System.out.println("\nYou already used this character!\n");
                        break anotherthing;
                    }


                    usedLetters+=userInput.toUpperCase(); //optionally added a feature to list letters that were already used, it shows both letters that were correct and then put in the blacklist, and incorrect letters
                    usedLetters+=" ";


                    userInputChar = userInput.toUpperCase().charAt(0);
                    for (int i =0; i<randomWord.length(); i++) {
                       
                        if (randomWord.charAt(i)==userInputChar){
                            System.out.println("Correct letter!\nYou scored +10!\n");
                            overScore += 10;
                            unrevWord[i] = eachLetters[i];
                            blackList += eachLetters[i]; // blacklisting letters that were already guessed correclty 
                            blackList += " "; //optionally added a space to separate banned letters
                            guessedLetter=true;//stating the letter guess as true, to ensure that the bottom if statement will be skipped
                            

                        }
                    }
                    
                    if (!guessedLetter) {//i meant this one
                    System.out.println("\nIncorrect guess!\n");
                    att--;//reducing attempts if "guessed letter" is false
                    }
                    break anotherthing;//finally breaking to return back and repeat




                    //word guess doesnt have blacklisting since there is only one correct guess to get
                } else if (userInput.length()>1 && userInput.matches("[a-zA-Z]+")) {

                    userInput = userInput.trim().toUpperCase(); //trimming is just for the safety that nothing gets wrong even thuogh it's not necessary

                    if (userInput.equalsIgnoreCase(randomWord)) {//since we already know  teh 
                        System.out.println("Correctly guessed the whole word!");
                        System.out.println("You got +10% to your final score"); //added optionally an additional reward for those that got the word correct with a word guess
                        overScore = ((10*randomWord.length())*1.1);//calculating the score (and increasign by 10 percent) for the sake of it to be always more than a simple letter by letter guess
                        for (int i =0; i<randomWord.length(); i++) {
                            unrevWord[i] = eachLetters[i];
                        }
                        
                    } else {
                        System.out.println("\nYour word guess is incorrect!\n");
                        att--; //reducing attempts
                        
                    }
                    break anotherthing;

                } else {
                    System.out.println("\nInvalid input!\n");
                    break anotherthing;
                }


            }
        }
        //lastly outputting the statistics
        System.out.println("\n\n");
        for (int i =0; i<randomWord.length(); i++){
                    System.out.print(unrevWord[i]+" ");
                }

        System.out.println("\n\n");
        if (guessedWord) {
            System.out.println("\n\n---------   YOU WON    ---------\n      Thanks for playing!\n--------------------------------");
        } else {
            System.out.println("\n\n---------  YOU LOST    ---------\nNo one will ever know what is \nbehind those underscores...\n\nJust kidding. It was:\n"+randomWord.toUpperCase()+"\n--------------------------------");
        }
        sc.close();
    }
}
