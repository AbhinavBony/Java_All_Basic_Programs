package org.DataStructure;

import java.util.*;
public class Test_Class {
    public static void main(String[] args) {
        System.out.print("Enter The Length of Array: ");
        Scanner scanner = new Scanner(System.in);
        int length = scanner.nextInt();
        scanner.nextLine();// consume the next line.
        List<String> stringList = new ArrayList<String>(length);
        for (int i=0; i < length; i++){
            System.out.println("Enter The "+ (i+1)+ " value: ");
            stringList.add(scanner.nextLine());
        }
        System.out.println("The data inside list are: "+ stringList);
//        List<String> stringStream = stringList.stream().sorted().toList();
//        System.out.println("The List in Sorted form is: "+ stringStream);
//        Iterator<String> itr = stringList.iterator();
//        System.out.println("Elements inside the list are: ");
//        while (itr.hasNext()){
//            String element = itr.next();
//            System.out.print(element+" ");
//        }
        ListIterator<String> listIterator= stringList.listIterator();
        System.out.println("Traversing List in forward direction: ");
        while (listIterator.hasNext()){
            System.out.println(listIterator.next());
        }
        System.out.println("\n\nTraversing List in reverse direction");
        while (listIterator.hasPrevious()){
            System.out.println(listIterator.previous());
        }
    }
}
