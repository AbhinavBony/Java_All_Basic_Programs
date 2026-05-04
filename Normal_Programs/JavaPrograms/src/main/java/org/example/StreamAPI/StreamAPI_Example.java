package org.example.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Example_1_Stream{
    public static void streamFirstExample(){
        /*
        System.out.println("Enter The Number of Students inside the list: ");
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        scanner.nextLine();
        ArrayList<Integer> numbers = new ArrayList<Integer>(count);
        for (int i=0; i < count; i++){
            System.out.print("Enter The Name of "+ (i+1)+" Student: ");
            numbers.add(scanner.nextInt());
        }
        Stream<Integer> streamNumbers = numbers.stream();
        System.out.println("Numbers is Stream are: ");
        streamNumbers.forEach(System.out::println); // printing the names in stream format.

        List<Integer> numbers = Arrays.asList(16,12,9,2,20,15);
        Stream<Integer> streamNumbers = numbers.stream();
        System.out.println("Printing Numbers in Stream");
        streamNumbers.forEach(System.out::println);// printing numbers in stream using method reference.
        Stream<Integer> sortedNumbers = numbers.stream().sorted();
        System.out.println("Printing Numbers in Sorted form");
        sortedNumbers.forEach(System.out::println);// printing the numbers in stream in sorted form.
        Stream<Integer> filterNumbers = numbers.stream().filter(n-> (n % 2==0));
        System.out.println("Printing Even numbers from the list");
        filterNumbers.forEach(System.out::println);// printing the even numbers in stream.
        long count = numbers.size();
        System.out.println("Elements Inside The list are: "+ count);
        Stream<Integer> mapNumbers = numbers.stream().map(n-> (n *2));
        System.out.println("Numbers Multiplied by 2 and printed");
        mapNumbers.forEach(System.out::println);
         */
    }
}
class Product{
    String name;
    int id;
    double price;

    public Product(String name, int id, double price) {
        this.name = name;
        this.id = id;
        this.price = price;
    }
}
public class StreamAPI_Example {
    public static void main(String[] args) {
        ArrayList<Product> productList = new ArrayList<Product>();
        productList.add(new Product("DellLaptop", 101, 56000));
        productList.add(new Product("HPLaptop", 115, 45677.76));
        productList.add(new Product("ASUSLaptop", 109, 55567.89));
        productList.add(new Product("AppleLaptop", 101, 76897.56));
//        List<Double> priceList = productList.stream().filter(p-> p.price> 50000)// filtering the data
//                .map(p->p.price).// fetching the data
//                collect(Collectors.toList());// collecting the data in list.
//        //System.out.println(priceList);
//        productList.forEach(product -> System.out.println(product.price));

//        List<Double> priceList = productList.stream().filter(p-> p.price> 50000).map(p-> p.price).collect(Collectors.toList());
//        System.out.println(priceList);

        //List<String>newPrice= productList.stream().filter(p-> p.price==56000).map(p-> p.name).collect(Collectors.toList());
        //System.out.println(newPrice);

//        List<String> productName = productList.stream().filter(p-> p.price> 50000).map(p-> p.name).toList();
//        System.out.println("Name of the products greater than 50k: "+ productName);
//        List<Integer> productId = productList.stream().filter(p-> p.price > 50000).map(p-> p.id).toList();
//        System.out.println("ID of the products greater than 50k: "+ productId);

        //summing of all the products price.

//        double priceOfAllProducts = productList.stream().collect(Collectors.summingDouble(Product-> Product.price));
//        System.out.println("Sum of all the products price are: "+ priceOfAllProducts);

        // Finding Max & Min inside a list.

//        Product product1= productList.stream().max((p1, p2)-> p1.price > p2.price ? 1:-1).get();
//        System.out.println(product1.price);
//        List<Integer> list = Arrays.asList(10,16,20,15,9,17,11);
//        Stream<Integer>printValues = list.stream();
//        int maxNum = list.stream().max((l1, l2)-> l1 > l2 ? 1: -1).get();
//        System.out.print("The Stream data is: ");
//        printValues.forEach(p-> System.out.print(p+" "));
//        System.out.println("\nMax Value is: "+maxNum);
//        int minNum = list.stream().min((m1, m2)-> m1 > m2 ? 1: -1).get();
//        System.out.println("Min Value is: "+ minNum);

        // Counting of no.of Elements inside the list

//        long count = productList.stream().filter(p-> p.price > 50000).count();
//        System.out.println("Greater the 50K price are: "+ count);

        List<Integer> numbers = Arrays.asList(5,7,1,2,9,3,4);
        System.out.print("The Numbers list is: ");
        numbers.stream().forEach(n-> System.out.print(n+" "));
        System.out.print("\nNumbers greater than 5 are: ");
        long count = numbers.stream().filter(n-> n > 2).count();
        System.out.print(count);
    }
}
