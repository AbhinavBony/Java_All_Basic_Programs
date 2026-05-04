package org.example;

import java.util.Scanner;

class Manual_Password{
    public static void passwordSetter(){
        /*
        Enter a Password with following conditions:
        1. Must contain at least one capital letter. (A-Z)
        2. Must contain at least one numeric character. (0-9)
        3. Must contain at least one symbol character. (!@#$%&*&)
        4. Password Should Not Contain Any Spaces Between Them.
         */

        System.out.println("""
                1. Must contain at least one capital letter. (A-Z)
                2. Must contain at least one numeric character. (0-9)
                3. Must contain at least one symbol character. (@#$)
                4. Password Should Not Contain Any Spaces Between Them.
                """);
        System.out.print("Enter Your Password: ");
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine().trim();
        if (password.contains(" ")){
            System.out.println("Password Should Not Contain Spaces!!!");
        }else {
            boolean hasUpperCase = false;
            boolean hasLowerCase = false;
            boolean hasSymbols = false;
            boolean hasDigits = false;
            for (int i=0; i < password.length(); i++){
                char c = password.charAt(i);
                if (Character.isUpperCase(c)){
                    hasUpperCase=true;
                }
                if (Character.isLowerCase(c)){
                    hasLowerCase=true;
                }
                if (Character.isDigit(c)){
                    hasDigits=true;
                }
                if ((c=='@')|| (c=='#')||(c=='$')){
                    hasSymbols=true;
                }
            }
            if (hasUpperCase && hasLowerCase && hasSymbols && hasDigits){
                System.out.println("Password Format is Correct!!");
                System.out.println("Your Password is: "+ password);

            }else {
                System.out.println("Password Format is Wrong!!");
                if (!hasUpperCase){
                    System.out.println("Must contain at least one capital letter. (A-Z)");
                }if (!hasLowerCase){
                    System.out.println("Must contain at least one small letter. (a-z)");
                }if (!hasSymbols){
                    System.out.println("Must contain at least one symbol character. (@#$)");
                }if (!hasDigits){
                    System.out.println("Must contain at least one numeric character. (0-9)");
                }
            }
        }
    }
}
public class Test_5 {
    public static void main(String[] args) {
        //Manual_Password.passwordSetter();
        /*
        1. Set UserName for Login and use domain name as @gmail.com
        2. Set The Password For That Using Some Conditions.
         */

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your User Name: ");
        String userName = scanner.nextLine().trim();
        boolean hasSmallLetters= false;
        boolean hasCapitalLetters = false;
        boolean hasDigits = false;
        boolean endsWithGmail = false;
        boolean containSpace= true;
            for (int i=0; i < userName.length(); i++){
                char c = userName.charAt(i);
                if (Character.isLowerCase(c)){
                    hasSmallLetters=true;
                }
                if (Character.isUpperCase(c)){
                    hasCapitalLetters=true;
                }
                if (Character.isDigit(c)){
                    hasDigits=true;
                }
                if (userName.endsWith("@gmail.com")){
                    endsWithGmail=true;
                }
                if (userName.contains(" ")){
                    containSpace= false;
                }
            }
        if (endsWithGmail && hasCapitalLetters && hasSmallLetters && hasDigits && containSpace){
            System.out.println("Your Username is: "+ userName);
        }else {
            System.out.println("Your Username Format is Wrong!!!");
            if (!endsWithGmail){
                System.out.println("Please enter the domain name of username!!!");
            }
            if (!hasSmallLetters){
                System.out.println("Must Contain at least small letters!!!");
            }
            if (!hasCapitalLetters){
                System.out.println("Must Contain at least capital letters!!!");
            }
            if (!hasDigits){
                System.out.println("Must Contain at least numbers in username!!!");
            }
            if (!containSpace){
                System.out.println("Should Not Contain any spaces between them!!!");
            }
        }
    }
}

