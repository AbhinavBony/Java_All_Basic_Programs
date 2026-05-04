package org.example;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

class Example_Programs{
    public static void otpGenerator(){
        // OTP Generator.
        System.out.println("Enter Length of OTP needs to be Generated 4 or 6.\nEnter the Length Now");
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int length = scanner.nextInt();
        char [] otp = new char[length];
        String numbers = "0123456789";
        if (length==4 || length==6){
            for (int i=0; i < length; i++){
                otp[i]= numbers.charAt(random.nextInt(numbers.length()));
            }
            System.out.print("OTP of"+ length+" Digits are: ");
            for (char OTP:otp){
                System.out.print(OTP);
            }
        }else {
            System.out.println("Invalid Length of OTP entered");
        }
    }
    public static void passwordGenerator(){
        // Random Password Generator.
        System.out.println("Random Password of 8 digit will be Generated");
        String capital_letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String small_letters = "abcdefghijklmnopqrstuvwxyz";
        String symbols = "@!#$%&()_";
        String numbers = "0123456789";
        String pass = capital_letters + small_letters+ symbols + numbers;
        Random random = new Random();
        char [] password = new char[8];
        for (int i=0; i < password.length; i++){
            password[i] = pass.charAt(random.nextInt(pass.length()));
        }
        System.out.print("Random Password Generated: ");
        for (char Password: password){
            System.out.print(Password);
        }
    }
    public static void guessNumber(){
        // Guess The Number Game.
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Welcome To Guess The Number Game.\nYou Can Guess The Number Between 1 to 10.\nYou Will Be Getting 5 Trials to Guess The Number.");
        int userInput;
        int noOfTrials=5;
        int computerInput = random.nextInt(10)+1;
        boolean numberGuess = false;
        try{
            while (!numberGuess && noOfTrials>0){
                System.out.println("You Have "+ noOfTrials+" Trials Left!!!");
                System.out.print("Now Enter A Number To Guess: ");
                userInput = scanner.nextInt();
                if (userInput > 0 && userInput <= 10){
                    if (userInput== computerInput){
                        numberGuess= true;
                    }else if (userInput > computerInput){
                        System.out.println("You Guessed It Too High.Please Try Again!!!");
                    }else {
                        System.out.println("You Guessed It Too Low.Please Try Again!!!");
                    }
                }else {
                    System.out.println("You Entered The Number less than equal to 0 or greater than 10.");
                    break;
                }
                if (numberGuess){
                    System.out.println("\nYOU WON!!!\nYou Guessed it right..");
                    break;
                }else {
                    noOfTrials--;
                }
                if (noOfTrials==0){
                    System.out.println("\nYou Loose!!!You Ran Out Of Trials\nThe Number was: "+ computerInput);
                    break;
                }
            }
        }catch (InputMismatchException e){
            System.out.println("Invalid Input Entered");
        }
        finally {
            System.out.println("Thanks For Playing!!!");
        }
    }
    public static void guessWord(){
        System.out.println("Welcome To Guess The Fruit Name Game!!!\nYou Have Been Given 5 Trials To Guess The Correct Fruit Name");
        String [] words= {"apple", "banana", "kiwi", "pineapple", "orange"};
        Scanner scanner =  new Scanner(System.in);
        Random random = new Random();
        String wordToGuess = words[random.nextInt(words.length)];
        //System.out.println(wordToGuess);
        char [] guessedWord = new char[wordToGuess.length()];
        Arrays.fill(guessedWord, '-');
        int noOfTrials = 5;
        boolean wordFound = false;
        while (noOfTrials>0 && !wordFound){
            System.out.println("Word To Guess: "+ new String(guessedWord));
            System.out.print("Enter A Word: ");
            boolean found = false;
            char guess = scanner.next().toLowerCase().charAt(0);
            for (int i=0 ; i< wordToGuess.length(); i++){
                if (wordToGuess.charAt(i)== guess){
                    guessedWord[i]= guess;
                    found=true;
                }
            }
            if (!found){
                noOfTrials--;
                System.out.println("Wrong Guess!!\nYou have only "+ noOfTrials+" left");
            }
            if (wordToGuess.equals(new String(guessedWord))){
                wordFound= true;
                System.out.println("Word To Guess: "+ new String(guessedWord));
            }
            if (wordFound){
                System.out.println("\nCongrats!!! You Guessed The Word with "+ noOfTrials+ " Trials left");
            }
            if (noOfTrials==0){
                System.out.println("\nSorry You Ran Out Of Attempts\nThe Word was: "+ wordToGuess);
            }
        }
    }
}
public class Test_1 {
    public static void main(String[] args) {
        //Example_Programs.otpGenerator();
        //Example_Programs.passwordGenerator();
        //Example_Programs.guessNumber();
        Example_Programs.guessWord();
    }
}
