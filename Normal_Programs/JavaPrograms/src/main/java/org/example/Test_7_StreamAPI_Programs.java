package org.example;

import javax.swing.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class    Test_7_StreamAPI_Programs {
    public static void main(String[] args) {
        /*
        int [] arr = {10,2,6,8,11,1,5};// primitive data type.
        IntStream intStream = Arrays.stream(arr);
        System.out.print("Printing stream data primitive data:  ");
        intStream.forEach(System.out::println);

        Integer [] a = {2,5,7,1,9,3};// using wrapper class.
        Stream<Integer> stream = Stream.of(a);
        System.out.println("Printing the object data in stream: ");
        stream.forEach(System.out::println);

        int [] array = {30,40,50,20,90,100,50};
        System.out.println("Array is: "+ Arrays.toString(array));
        IntStream intStream1 = Arrays.stream(array);
        System.out.println("Array Second smallest element: ");
        int secondSmallest = intStream1.sorted().skip(1).findFirst().orElseThrow();
        System.out.println(secondSmallest);
         */

        List<Integer> list = Arrays.asList(5,1,2,7,8,9,3,9,2,5);
        Stream<Integer> integerStream = list.stream();
        System.out.print("Stream Data: ");
        integerStream.forEach(n-> System.out.print(n+" "));
        System.out.println("\n=====================================");
        System.out.print("\nData Greater then 5 are: ");
        list.stream().filter(n-> n> 5).toList().forEach(p-> System.out.print(p+" "));// filtering out numbers greater than 5.
        System.out.print("\nData Greater then 5 are: ");
        list.stream().filter(n-> n< 5).toList().forEach(p-> System.out.print(p+" "));// filtering out numbers smaller than 5.
        System.out.println("\n=====================================");
        System.out.print("Even Numbers inside the list are: ");
        list.stream().filter(n-> n %2==0).toList().forEach(p-> System.out.print(p+" "));
        System.out.print("\nOdd Numbers inside the list are: ");
        list.stream().filter(n-> n%2!=0).forEach(p-> System.out.print(p+" "));
        System.out.println("\n=====================================");
        System.out.print("Multiplying each elements by 2 and result is: ");
        list.stream().map(n-> n * 2).forEach(p-> System.out.print(p+" "));
        System.out.println("\n=====================================");
        Integer sum = list.stream().reduce(1, Integer::sum);
        System.out.println("Sum of the numbers are: "+ sum);
        System.out.println("\n=====================================");
        System.out.println("Perform Peek Operation: ");
        list.stream().map(n-> n* n).peek(p-> System.out.print(p+" ")).toList();
        System.out.println("\n=====================================");
        System.out.print("After removing duplicate elements list is: ");
        list.stream().distinct().forEach(n-> System.out.print(n+" "));
        System.out.println("\n=====================================");
        System.out.println("Sorting the elements in ascending order: ");
        list.stream().distinct().sorted(Comparator.naturalOrder()).forEach(n-> System.out.print(n+" "));
        System.out.println("\nSorting the elements in descending order: ");
        list.stream().distinct().sorted(Comparator.reverseOrder()).forEach(m-> System.out.print(m+" "));
        System.out.println("\n=====================================");
        List<String> words = Arrays.asList("Kiwi", "Apple", "Banana", "Pineapple", "Orange", "Mango");
        System.out.println("Words are: ");
        words.stream().forEach(n-> System.out.print(n+" "));
        System.out.println("\n=====================================");
        System.out.print("Words in Sorted order are: ");
        words.stream().sorted().forEach(w-> System.out.print(w+" "));
        System.out.print("\nWords in Sorted in reverse order are: ");
        words.stream().sorted(Comparator.reverseOrder()).forEach(s-> System.out.print(s+" "));
        System.out.println("\n=====================================");
        System.out.println("Sorting on the basis of length of the word in ascending order:  ");
        words.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);
        System.out.println("=====================================");
        System.out.println("Sorting on the basis of length of the word in descending order:  ");
        words.stream().sorted(Comparator.comparingInt(String::length).reversed()).forEach(System.out::println);

        List<Integer> numberList = Arrays.asList(4,6,7,1,9,2,3);
        System.out.println("List is: "+ numberList);
        List<Integer> streamNumbers = numberList.stream().filter(n-> n%2==0).map(x-> x * x).toList();
        System.out.println("After Filtering and squaring numbers: "+ streamNumbers);
    }
}
