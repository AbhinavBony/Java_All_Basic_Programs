package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class CRUD_Operation {
    public static ArrayList<String> names = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Welcome to CRUD Operation!!!");
        boolean exit = false;
        while (!exit){
            System.out.println("1. To add item");
            System.out.println("2. To read item");
            System.out.println("3. To update item");
            System.out.println("4. To delete item");
            System.out.println("5. To Exit The Program");
            System.out.print("Enter Your Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();// consume extra line.
            switch (choice){
                case 1: addItem();
                break;
                case 2: readItem();
                break;
                case 3: updateItem();
                break;
                case 4: deleteItem();
                break;
                case 5: exit=true;
                    System.out.println("Thanks For Using CRUD APP!!!");
                break;
                default:
                    System.out.println("Wrong Choice!!!");
                    break;
            }
        }
    }
    public static void addItem(){
        System.out.print("Enter The Number of items need to add: ");
        int noOfItem= scanner.nextInt();
        scanner.nextLine();// consumes extra line.
        while (noOfItem > 0){
            System.out.print("Enter The Item name: ");
            String item = scanner.nextLine();
            names.add(item);
            noOfItem--;
        }
        System.out.println("All Items Added Successfully!!!");
    }
    public static void readItem(){
        System.out.println("Names of All Items are: ");
        for (String Items: names){
            System.out.println(Items);
        }
    }
    public static void updateItem(){
        System.out.print("Enter the index to update item: ");
        int index = scanner.nextInt()-1;
        scanner.nextLine();// consume extra line.
        if (index>=0 && index < names.size()){
            System.out.print("\nEnter the new item now: ");
            String newItem = scanner.nextLine();
            names.set(index, newItem);
            System.out.println("\nItem Updated successfully!!!");
        }else {
            System.out.println("Invalid Index entered");
        }
    }
    public static void deleteItem(){
        System.out.print("Enter The index to remove the item from list: ");
        int index = scanner.nextInt()-1;
        scanner.nextLine();// consume extra line.
        if (index>=0 && index< names.size()){
            names.remove(index);
            System.out.println("Item removed successfully!!");
        }else {
            System.out.println("Invalid Index Entered!!!");
        }
    }
}
