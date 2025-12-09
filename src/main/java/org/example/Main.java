package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.printf("Please enter your current age: ");

        int userNum = input.nextInt();
        int ageLeft = 100 - userNum;
        System.out.println("You have " + ageLeft + " years left until you turn 100 years old.");
        input.close();
    }
}