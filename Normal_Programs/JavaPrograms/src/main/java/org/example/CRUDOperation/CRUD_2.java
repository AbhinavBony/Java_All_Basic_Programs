package org.example.CRUDOperation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CRUD_2 {
    public static List<CompanyEmployee> employees = new ArrayList<CompanyEmployee>();
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Welcome to CRUD Operation APP!!!");
        boolean exit = false;
        while (!exit){
            System.out.println("1. To add employee details");
            System.out.println("2. To read employee details");
            System.out.println("3. To update employee details");
            System.out.println("4. To delete employee details");
            System.out.println("5. To Exit The employee database!!!");
            System.out.print("Enter Your Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();// consume extra line.
            switch (choice){
                case 1: addEmployee();
                    break;
                case 2: readEmployee();
                    break;
                case 3: updateEmployee();
                    break;
                case 4: deleteEmployee();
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
    public static void addEmployee(){
        System.out.print("Enter The Number of employee details to be entered: ");
        int noOfEmployee = scanner.nextInt();
        scanner.nextLine();// consume extra line.
        while (noOfEmployee > 0){
            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Employee Id: ");
            int id = scanner.nextInt();
            scanner.nextLine();// consume extra line.
            System.out.print("Enter Employee Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();// consume extra line.
            employees.add(new CompanyEmployee(name, id, age));
            noOfEmployee--;
        }
        System.out.println("Data Added Successfully!!!");
    }
    public static void readEmployee(){
        System.out.println("List of All Employees are: ");
        for (CompanyEmployee employeeDetails: employees){
            System.out.println(employeeDetails);
        }
    }
    public static void updateEmployee(){
        System.out.print("Enter The Index Value To Update: ");
        int index = scanner.nextInt()-1;
        scanner.nextLine();// consume extra line.
        if (index>=0 && index < employees.size()){
            System.out.print("Enter The New Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter The New Id: ");
            int id = scanner.nextInt();
            scanner.nextLine();// consume extra line.
            System.out.print("Enter The New Age: ");
            int age = scanner.nextInt();
            employees.set(index, new CompanyEmployee(name, id, age));
            System.out.println("Employee details updated successfully!!!");
        }else {
            System.out.println("Invalid Index entered!!!");
        }
    }
    public static void deleteEmployee(){
        System.out.print("Enter The Index Value to Delete: ");
        int index = scanner.nextInt()-1;
        if (index>=0 && index < employees.size()){
            employees.remove(index);
            System.out.println("Employee Details removed successfully!!!");
        }else {
            System.out.println("Invalid Index Entered...");
        }
    }
}
