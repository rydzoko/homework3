package stringsJava;

import java.util.Scanner;

public class StringsJava1to12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //////////////////////
        System.out.println("\n\ntask1\n\n");
        String userInput="";
        for (;userInput.isBlank();) {
            System.out.println("Enter your name: ");
            userInput = sc.next();
            sc.nextLine();
        }

        System.out.println("the length:"+(userInput.length()));
        System.out.println("First: "+userInput.charAt(0)+" and Last: "+userInput.charAt(userInput.length()-1)+" characters");

        /////////////////////
        
        
        System.out.println("\n\ntask2\n\n");
        System.out.println("User name checker, at least 5 characters and no spaces");
        boolean containsSpace;
        for (;;) {
            userInput = sc.nextLine();
            containsSpace  = userInput.contains(" ");
            if (userInput.length()<5 || containsSpace) {
                System.out.println("Error, try again");
            }
            else {
                System.out.println("Success!");
                break;
            }
        }

        /////////////////////
        

        System.out.println("\n\ntask3\n\n");
        System.out.println("Enter your university email: ");
        for (;;) {
            userInput = sc.nextLine();
            
            if ((userInput.endsWith("@university.edu")) && (userInput.length()>18) && !(userInput.contains(" "))) {
                System.out.println("Success!");
                break;
            } else {
                System.out.println("Incorrect email was entered (requirements: no spaces, must be at least 3 character length name, must end with @university.edu)");
            }
        }

        /////////////
        System.out.println("\n\ntask4\n\n"); 
        System.out.println("Enter your full name: ");
        char userNameChar = ' ';
        char userSurnameChar = ' ';
        
        something:
        for (;;) {
            userInput=sc.nextLine();
            if (userInput.contains(" ") && !(userInput.charAt(0)==' ')) {
            userNameChar = userInput.toUpperCase().charAt(0);
            for (int i =userInput.indexOf(' '); ;) {
                if (userInput.charAt(i+1) == ' ') {
                    i++;
                } else {
                userSurnameChar = userInput.toUpperCase().charAt(i+1);
                break something;}}
            } else {
                System.out.println("Please enter your full name correctly, (first, last, etc.)");
            }
        }
    
        System.out.println("Your full name initials: "+userNameChar+"."+userSurnameChar);

    /////////////////////
  
  
    System.out.println("\n\ntask5\n\n");
    System.out.println("Enter any sentence containing 'java' in it, (like describe what is it): ");
    String replace="";
    for (;;){
    userInput = sc.nextLine();
    if (userInput.toLowerCase().contains("java")) {
        replace = userInput.toLowerCase().replace("java", "programming");
        break;
    } else {
        System.out.println("Try again");
    }


    }

    System.out.println("\n"+replace);


    //////////////////////////

    System.out.println("\n\ntask6\n\n");

    System.out.println("Enter a userInput with more than or equal to 5 letters: ");
    
    String userInputBegin = " ";
    String userInputEnd = " ";
    for (;;) {
        userInput = sc.nextLine();
    if (userInput.length()>=5 && !(userInput.contains(" "))) {
        userInputBegin = userInput.substring(0,3);
        userInputEnd = userInput.substring(userInput.length()-2, userInput.length());
        break;
    } else {
        System.out.println("Please, let the amount of letters be more than or equal to 5, and zero spaces");
    }
    }

    System.out.println(userInputBegin.toUpperCase()+" - is the first 3 letters. "+userInputEnd.toUpperCase()+" - is the last 2.");


    /////////////////////////////
    System.out.println("\n\ntask7\n\n");
    System.out.println("Enter a userInput or a sentence to be processed: ");
    userInput = sc.nextLine();
    int count = 0;
    for (int i =0; i<userInput.length();i++) {
        if (userInput.toLowerCase().charAt(i) == 'a' || userInput.toLowerCase().charAt(i) == 'e' || userInput.toLowerCase().charAt(i) == 'i' || userInput.toLowerCase().charAt(i) == 'o' || userInput.toLowerCase().charAt(i) == 'u' || userInput.toLowerCase().charAt(i) == 'y'){
            count++;
        }
    }

    System.out.println("Amount of vowels in your input: "+count);



    ////////////////////////////////
    System.out.println("\n\ntask8\n\n");
    System.out.println("Enter a text containing at least one number: ");
    userInput = sc.nextLine();
    int countDig = 0;
    
    for (int i =0; i<userInput.length(); i++) {
        if (Character.isDigit(userInput.charAt(i))){
            countDig++;
        }
    }

    System.out.println("Amount of digits in your input: "+countDig);



    //////////////////////////////////
    System.out.println("\n\ntask9\n\n");

    System.out.println("Enter a userInput or a sequence of userInputs (sentence): ");
    userInput = sc.nextLine();

    for (int i = userInput.length()-1 ; i>=0; i--){
        System.out.println(userInput.charAt(i));
    }
    ///////////////////////
    System.out.println("\n\ntask10\n\n");
    
    System.out.println("Enter a palindrome or any other userInputs");
    userInput= sc.nextLine();
    String reverse="";
    for (int i = userInput.length()-1; i>=0 ; i--) {
        reverse += userInput.charAt(i);
    }


    if (userInput.equalsIgnoreCase(reverse)){
        System.out.println("Your input is polindrome!\n"+userInput.toUpperCase()+" (original) = "+reverse.toUpperCase()+" (reversed)");
    } else {
        System.out.println("Your input is NOT polindrome.\n"+userInput.toUpperCase()+" (original) != "+reverse.toUpperCase()+" (reversed)");
    }


    //////////////////////////
    System.out.println("\n\ntask11\n\n");
    String sometext = "  hey   world   for someone!  ";
        int userInputCount = 0;

        for (int i = 0; i < sometext.length();i++) {
            if (sometext.charAt(i) != ' ') { 
                if (i == 0 || sometext.charAt(i- 1) == ' ') {
                    userInputCount++;
                }
            }
        }
        System.out.println("userInput count is at: " + userInputCount);



        ///////////////////
        System.out.println("\n\ntask12\n\n");
        System.out.println("Let's find the most frequent character, enter a userInput: ");
        userInput = sc.nextLine();

    
        char mostFreq = userInput.charAt(0);
        int maxCount = 0;

        for (int i = 0; i < userInput.length(); i++) {
            char current = userInput.charAt(i);
            int count1 = 0;

            for (int j = 0; j < userInput.length(); j++) {
                if (userInput.charAt(j) == current) {
                    count1++;
                }
            }

            if (count1 > maxCount) {
                maxCount = count1;
                mostFreq = current;
            }
        }
        System.out.println("Most frequent character: " + mostFreq);
    
    sc.close();
    }


}
