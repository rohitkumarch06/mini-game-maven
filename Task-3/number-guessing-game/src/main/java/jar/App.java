package com.rohit.game;

import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1;
        int guess = 0;

        System.out.println("🎮 Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > number) {
                System.out.println("Number is high, so please take some smaller value!");
            } else if (guess < number) {
                System.out.println("Number is low, so please take some greater value!");
            } else {
                System.out.println("🔥 Correct! You won this game!");
            }
        }
        sc.close();
    }
}
