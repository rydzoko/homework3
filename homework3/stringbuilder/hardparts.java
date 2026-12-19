package stringbuilder;

import java.util.Scanner;

public class hardparts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //task7
        System.out.print("Enter ANY sentence: ");
        String sent = sc.nextLine();
        StringBuilder nospaces = new StringBuilder(sent);

        for (int i = nospaces.length() - 1; i >= 0; i--) {
            if (nospaces.charAt(i) == ' ') {
                nospaces.deleteCharAt(i);
            }
        }
        System.out.println("Result: " + nospaces);

        //task   8
        System.out.print("Enter text: ");
        String txt = sc.nextLine();
        StringBuilder stars = new StringBuilder(txt);

        for (int i = 0; i < stars.length(); i++) {
            char ch = stars.charAt(i);
            if (ch >= '0' && ch <= '9') {
                stars.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + stars);

        //task9!!
        StringBuilder editor = new StringBuilder("Hello");
        int choice = 0;

        while (choice != 6) {
            System.out.println("===== TEXT EDITOR =====\n1. Append text\n2. Insert text\n3. Delete character\n4. Reverse text\n5. Show text\n6. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter text to append: ");
                String add = sc.nextLine();
                editor.append(add);
            } else if (choice == 2) {
                System.out.print("Enter position (0 to " + editor.length() + "): ");
                int pos = sc.nextInt();
                sc.nextLine();
                if (pos >= 0 && pos <= editor.length()) {
                    System.out.print("Enter text to insert: ");
                    String ins = sc.nextLine();
                    editor.insert(pos, ins);
                } else {
                    System.out.println("Invalid index.");
                }
            } else if (choice == 3) {
                if (editor.length() == 0) {
                    System.out.println("Text is empty.");
                } else {
                    System.out.print("Enter index (0 to " + (editor.length() - 1) + "): ");
                    int del = sc.nextInt();
                    sc.nextLine();
                    if (del >= 0 && del < editor.length()) {
                        editor.deleteCharAt(del);
                    } else {
                        System.out.println("Invalid index.");
                    }
                }
            } else if (choice == 4) {
                editor.reverse();
            } else if (choice == 5) {
                System.out.println("Current text: " + editor);
            } else if (choice == 6) {
                System.out.println("Exiting..");
            } else {
                System.out.println("Invalid choice.");
            }
        }

        //task10???
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];
        int sum = 0;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            names[i] = sc.nextLine();

            System.out.print("Enter age for student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();

            int g = -1;
            while (g < 0 || g > 100) {
                System.out.print("Enter grade (0-100) for student " + (i + 1) + ": ");
                g = sc.nextInt();
                if (g < 0 || g > 100) {
                    System.out.println("Invalid grade. Enter 0 to 100.");
                }
            }
            sc.nextLine();
            grades[i] = g;
            sum = sum + g;
        }

        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT! =====\n");
        for (int i =0;i < 3; i++) {
            report.append(i+1);
            report.append(". ");
            report.append(names[i]);
            report.append(" | Age:");
            report.append(ages[i]);
            report.append(" | Grade: ");
            report.append(grades[i]);
            report.append("\n");
        }
        double avg = sum / 3.0;
        report.append("\nAverage grade: ");
        report.append(String.format("%.2f", avg));

        String finalReport = report.toString();
        System.out.println(finalReport);




        
        sc.close();
    }
}
