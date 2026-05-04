package org.example;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Functional_Interfaces {
    public static void main(String[] args) {
        // Consumer Interface
        Consumer<String>printer = System.out::println;
        printer.accept("Hello Consumer World!!!");

        // Supplier Interface.
        Supplier<Double> randomNumber = Math::random;
        double randomNum= randomNumber.get();
        System.out.println("Random Number is: "+ randomNum);

        //Functional Interface.
        Function<Integer, String> intToStringConvo= integer -> "Number: "+ integer;
        String stringNumber = intToStringConvo.apply(45);
        System.out.println("String Number is: "+ stringNumber);

        //Predicate Interface.
        Predicate<String> isNullOrEmpty= str-> str==null|| str.isEmpty();
        System.out.println("Is Null Or Empty: "+ isNullOrEmpty.test(null));
        System.out.println("Is Null Or Empty: "+ isNullOrEmpty.test(""));
        System.out.println("Is Null Or Empty: "+ isNullOrEmpty.test(" "));
        System.out.println("Is Null Or Empty: "+ isNullOrEmpty.test("Hello Predicate world!!!"));
    }
}
