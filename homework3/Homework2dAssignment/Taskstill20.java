package Homework2dAssignment;

import java.util.Scanner;

public class Taskstill20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

//task11
        // System.out.println("////////////////////////");
        // int[] heheArray = {2,1,1,8,5,15,99,0};
        // int sum =0;


        // for (int i = 0; i<heheArray.length; i++ ) {
            
        //     if (i % 2 !=0) {
        //         System.out.print(heheArray[i]+" ");
        //         sum+= heheArray[i];
        //     }
        
        // }
        // System.out.println("\nThe sum of the values at odd indexes is: "+sum);


//task12 
        // System.out.println("////////////////////////");

        // int[] getArray = {8,6,39,-8,1,3,2,66,21,0};

        // int getCoun= 0;
        // for (int i =0; i<getArray.length; i++) {
        //     if (getArray[i]%3==0) {
        //         getCoun++;
        //     }
        // }

        // System.out.println("Numbers divisible by 3: "+getCoun);




//task13
// System.out.println("////////////////////////");

//         int[] userSearchArray = {7,2,3,1,6,3,5,9};
//         int userSearch, searchInd=0;
//         boolean found=false;

//         System.out.println("Enter a number to search its index: ");
//         userSearch = sc.nextInt();
        
        

//         for (int i =0; i<userSearchArray.length; i++) {
//             if (userSearch==userSearchArray[i]) {
//                 searchInd =i;
//                 found = true;
//                 break;
//             }
//         }
//         if (found) {
//             System.out.println("Idex: "+searchInd);
//         } else {
//             System.out.println("Not found");
//         }
        


//task14
// System.out.println("////////////////////////");

//         int[] goodArray = {12,7,45,-24,89};
        
//         System.out.println("Enter the limit: ");
//         int userLimit = sc.nextInt();

//         for (int i =0; i<goodArray.length; i++) {
//             if (userLimit<goodArray[i]) {
//                 goodArray[i] = userLimit;
//             }
//         }
//         System.out.println("\nArray with the user limit");
//         for (int i =0; i<goodArray.length;i++) {
//             System.out.print(goodArray[i]+" ");
//         }

    


//task15
// System.out.println("\n////////////////////////");

//         int[] thisArray = {100,50,300,25,210};
//         int thissum =0;
//         for (int i: thisArray) {
//             thissum+=i;
//         }
//         int avg=0; avg = thissum/thisArray.length;
//         System.out.println("total: "+thissum+"; while the average is: "+avg);



//task16 
// System.out.println("////////////////////////");

//         int[] thoughArray = new int[6];
//         for (int i=0;i<thoughArray.length; i++){
//             System.out.println("Enter the "+(i+1)+" number");
            
//             thoughArray[i] = sc.nextInt();
//             if (thoughArray[i]<0|| thoughArray[i]>100) {
//                 System.out.println("The score cannot be less than 0 or more than 100");
//                 i--;
//             }
//         }

//         int passCoun =0;

//         for (int i : thoughArray) {
//             if (i>=60) {
//                 passCoun++;
//             }
//         }

//         System.out.println("Passed: "+passCoun);

        






//task17
// System.out.println("////////////////////////");
        // int[] anyArray = {99,1,32,15,36,11,-2,-4};
        
        // int[] doubleAny = new int[anyArray.length];


        // System.out.println("\nOriginal array: ");
        // for (int i : anyArray) {
        //     System.out.print(i+" ");
        // }

        // System.out.println("\nDoubled array: ");
        // for (int i=0; i<anyArray.length;i++){
        //     doubleAny[i] = (anyArray[i]*2);
        //     System.out.print(doubleAny[i]+" ");
        // }





//task18
// System.out.println("////////////////////////");
        // int[] knowArray = {32,22,20,41,2,30,15};

        // int[] arrayKnown = {32,2,20,41,2,0,5};

        // int matchCoun = 0;

        // for (int i =0; i<knowArray.length; i++) {
        //     if (knowArray[i]==arrayKnown[i]) {
        //         matchCoun++;
        //     }
        // }

        // System.out.println("Match count: "+matchCoun);
        

        


//task19

        // int[][] walkArray = {
        //     {4,0,5},
        //     {6,2,3},
        //     {0,9,7}
        // };
        
        // for (int i =0; i<walkArray.length; i++) {
        //     int rowSum=0;
        //     for (int j=0;j<walkArray[i].length;j++ ){
        //         rowSum+=walkArray[i][j];
                
        //     }

        //     System.out.println("row "+i+": the sum is: "+rowSum);

        // }


//task20


        // int[][] doArray = {
        //         {1,55,78},
        //         {99,2,81},
        //         {133,1,53}
        // };
        // int larRow=0;
        // int j=0;
        // for (int i=0; i<doArray.length;i++){
        //     larRow=doArray[i][j];
        //     for (; j<doArray[i].length; j++){
        //         if (doArray[i][j]>larRow){
        //             larRow= doArray[i][j];
        //         }
        //     }
        //     System.out.println("The largest number in row "+ i+" is "+larRow);
        //     j=0;
        // }



        





        
        




        sc.close();
}
    
}


