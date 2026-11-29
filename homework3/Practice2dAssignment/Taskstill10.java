package Practice2dAssignment;

import java.util.Scanner;


public class Taskstill10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

//task1
    //     int[] ranArray = {2,1,6,8,1,4,2,6,1,0};


    //     for (int i = 0; i<ranArray.length; i++ ) {
    //         if (i % 2 == 0) {
    //             System.out.print(ranArray[i]+" ");
    //     }
    // }

//task2

        // int[] netArray = {8,6,3,-8,1,3,2,-7,-2,-0};

        // int netsum= 0;
        // for (int i =0; i<netArray.length; i++) {
        //     if (netArray[i]>0) {
        //         netsum += netArray[i];
        //     }
        // }

        // System.out.println("The sum of the array is: "+netsum);



//task3

        // int[] userArray = new int[8];

        // for (int i =0; i<userArray.length; i++) {
        //     System.out.println("Enter the "+(i+1)+" number: ");
        //     userArray[i] = sc.nextInt();
        // }
        // System.out.println();


        // for (int j =0; j<userArray.length; j++){
        //     if (userArray[j]>= 10 && userArray[j]<=20) {
        //     System.out.print(userArray[j]+" ");
        //     }
        // }


//task4

        // int[] okArray = {-22,7,-15,-24,89,-2,5};
        // int least=okArray[0];
        // int ind = 0;

        // for (int i =0; i<okArray.length; i++) {
        //     if (least>okArray[i]) {
        //         least = okArray[i];
        //         ind = i;

        //     }
        // }

        // System.out.println("The smallest"+least+". While its index is: "+ind);


//task5

        // int[] noArray = {-22,7,-15,-24,89,-2,5};
        
        // System.out.println("Original array: ");
        // for (int i =0; i<noArray.length; i++) {
        //         System.out.print(noArray[i]+" ");
        //         noArray[i] += 5;
        // }


        // System.out.println("Updated with 5 being added to each: ");
        // for (int i =0; i<noArray.length; i++) {
        //         System.out.print(noArray[i]+" ");
        // }



//task6 
        
        // int[] thenArray = {22,-7,-15,24,89,-2,5};

        // int first = thenArray[0];
        // int lateCoun = 0;
        // System.out.println("Array: ");
        // for (int i =0; i<thenArray.length; i++) {
        //         System.out.print(thenArray[i]+" ");
        //         if (first< thenArray[i])
        //                 lateCoun++;
                
        // }

        // System.out.println("\ncount: "+lateCoun);






//task7

        // int[] thatArray = {4,1,3,55,6,-11,2,4};
        // int hereArrayInd = 0;

        // int[] hereArray = new int[thatArray.length+1];


        // System.out.println("First array: ");
        // for (int i =0; i<thatArray.length; i++) {
        //         System.out.print(thatArray[i]+" ");
        //         if (thatArray[i]%2==0) {
        //                 hereArray[hereArrayInd] = thatArray[i];
        //                 hereArrayInd ++;
        //         }
        // }

        // System.out.println("\nArray only even numbers: ");
        // for (int i =0; i<hereArrayInd; i++) {
        //         System.out.print(hereArray[i]+" ");
        // }




//task8

        // int[] tempArray = {25,12,20,21,28,30,15};
        // int indAmo = tempArray.length, avg=0;;
        // int sum=0, abo=0;

        // for (int i =0; i<tempArray.length;i++) {
        //         sum += tempArray[i];
                
        // }

        // avg = sum/indAmo;

        // for (int i =0; i<tempArray.length;i++) {
        //         if (avg>tempArray[i]) {
        //                 abo++;
        //         }
                
        // }
        

        // System.out.println("Average temperature is: "+avg+"; Above average: "+abo);


//task9

        // int[][] nowArray = {
        //         {1,5,1},
        //         {5,2,8}
        // };

        
        // for (int i =0; i<nowArray.length;i++) {
        //         System.out.print("{");
                
        //         for (int j=0; j<nowArray[i].length; j++) {
        //                 System.out.print(nowArray[i][j]+" ");
        //         }

        //         System.out.print("} ");
                
        // }


//task10


        // int[][] afterArray = {
        //         {1,5,0},
        //         {0,2,8},
        //         {0,1,2}
        // };

        // int zeroAmo =0;

        
        // for (int i =0; i<afterArray.length;i++) {
        //         for (int j = 0; j<afterArray[0].length; j++){
        //              if (afterArray[i][j]==0) {
        //                 zeroAmo++;
        //              }   
        //         }
        // }

        // System.out.println("Amount of zeros: "+zeroAmo);







        System.out.println("////////////////////////");

        int[] thoughArray = new int[6];
        for (int i=0;i<thoughArray.length; i++){
            System.out.println("Enter the "+(i+1)+" number");
            
            thoughArray[i] = sc.nextInt();
            if (thoughArray[i]<0) {
                System.out.println("The score cannot be less than 0");
                i--;
            }
        }

        int passCoun =0;

        for (int i : thoughArray) {
            if (i>=60) {
                passCoun++;
            }
        }

        System.out.println("Passed: "+passCoun);



        





        
        

        











        sc.close();
}
    
}
