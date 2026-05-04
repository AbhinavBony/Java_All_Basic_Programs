package org.example.StreamAPI;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Test_3 {
    public static void main(String[] args) {
//        int [] a = {1,2,3,4,5,6,7};// primitive data type.
//        IntStream intStream = Arrays.stream(a);
//        intStream.forEach(System.out::println);
//
//        Integer [] arr = {10,20,30,40,50,60};// Wrapper class.
//        Stream<Integer> data = Stream.of(arr);
//        data.forEach(System.out::println);

//        List<String> strings = Arrays.asList("Rahul", "Abhishek", "Chandan", "Gagan", "Shyam","Abhinav");
//        System.out.println("names are: ");
//        strings.forEach(System.out::println);
//        System.out.println("Names in Upper Case: ");
//        Stream<String> names = strings.stream();
//        names.map(String::toUpperCase).forEach(System.out::println);
//        System.out.println("Names starts with A are: ");
//        Stream<String> names = strings.stream();
//        //names.filter(n-> n.startsWith("A")).forEach(System.out::println);
//        List<String>nameStartWith= names.filter(n->n.startsWith("A")).toList();


//        List<Integer>  nums = Arrays.asList(1,2,3,4,5);
//        System.out.println("Nums Are: ");
//        nums.forEach(System.out::println);
//        Stream<Integer> stream= nums.stream();
//        System.out.println("Sum is: ");
//        int sum = stream.reduce(2, Integer::sum);// reduce method
//        System.out.println(sum);

        List<Integer> num = Arrays.asList(2,5,1,8,3,6,10,4);
        System.out.println("Nums are: ");
        num.forEach(System.out::println);
        System.out.println("Sorted Data are: ");
        Stream<Integer> stream = num.stream();
        stream.sorted().forEach(System.out::println);
        System.out.println("========================");
        num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);




        /*
        System.out.print("Enter The Number Of Elements Can be Entered: ");
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        scanner.nextLine();// consume extra line.

        ArrayList<Integer> numbers = new ArrayList<Integer>(count);
        for (int i=0; i < count; i++){
            System.out.print("Enter The "+ (i+1)+ " Data: ");
            numbers.add(scanner.nextInt());
        }
        System.out.print("\nNumbers list in stream format: ");
        numbers.stream().forEach(n-> System.out.print(n+" "));// printing the data in stream format.

        // Summing of all the data in stream.
        //int sumOfNumbers = numbers.stream().collect(Collectors.summingInt(p-> p));// summing of all ints.
        int sumOfNumbers = numbers.stream().mapToInt(p->p).sum();
        System.out.println("\nSum of All numbers in Stream data: "+ sumOfNumbers);

        // Finding Max & Min values inside the given list.

        int maxNum = numbers.stream().max((num1, num2)-> num1 > num2 ? 1: -1).get();
        System.out.println("Maximum Number inside the list is: "+ maxNum);
        int minNum = numbers.stream().min((num1, num2)-> num1 > num2 ? 1: -1).get();
        System.out.println("Minimum Number Inside the list is: "+ minNum);

         */
    }
}
