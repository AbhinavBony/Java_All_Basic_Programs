package org.DataStructure;

import java.util.*;


public class LinkedList_Example {
    public static void main(String[] args) {
        /*
        System.out.print("Enter the List Initial Capacity: ");
        Scanner scanner = new Scanner(System.in);
        int length = scanner.nextInt();
        LinkedList <Integer>linkedList = new LinkedList<Integer>();
        scanner.nextLine();// counts the next line.
        System.out.println("Now Enter The Elements inside the linked list");
        for (int i=0; i < length; i++){
            System.out.print("Enter the "+(i+1)+" value inside the list: ");
         linkedList.add(scanner.nextInt());
        }
        System.out.println("Linked List data is: "+ linkedList);
        linkedList.addFirst(1000);
        linkedList.addLast(1006);
        System.out.println("Added data list: "+ linkedList);
        linkedList.add(3, 69);
        System.out.println("Updated list: "+ linkedList);
        Predicate<Integer> isEven = number-> number % 2 ==0;
        linkedList.removeIf(isEven);
        System.out.println(linkedList);

         */

        //========================================================================

        LinkedList <String>ll = new LinkedList<String>();
        ll.add("Abhinav Srivastava");
        ll.add("Chandan Kumar");
        ll.add("Aanshi Sharma");
        ll.add("Rajat Pandey");
        ll.add("Chirag");
    }
}
