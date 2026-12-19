package stringbuilder;

import java.util.Scanner;

public class easyparts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        //task 1?
        StringBuilder aword = new StringBuilder("java");

        aword.append(" is");
        aword.append(" fun");

        System.out.println(aword);
        //task2

        StringBuilder athing = new StringBuilder("i love programming");

        athing.insert(6, " java");


        System.out.println(athing);

        //task3

        StringBuilder yey = new StringBuilder("hello beautiful world");

        yey.delete(6, 16);
        System.out.println(yey);

        //task 4

        StringBuilder oke = new StringBuilder("I like pythin");
        oke.setCharAt(11, 'o');

        System.out.println(oke);

        //task5

        System.out.print("Enter a word: ");
        String line = sc.next();
        StringBuilder userin = new StringBuilder(line);
        System.out.println("original: "+userin);
        userin.reverse();

        System.out.println("its reverse: "+userin);

        //task6

        


        sc.close();


    }
    
}
