package org.example;

import java.util.ArrayList;
import java.util.Scanner;
class TestEmployee{
    private String empName;
    private int empId;
    private String companyName;

    public TestEmployee(String empName, int empId, String companyName) {
        this.empName = empName;
        this.empId = empId;
        this.companyName = companyName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return  "Employee Name: " + empName + ", Employee ID: " + empId + ", Company Name: " + companyName;
    }
}
public class ForEachMethod_Example {
    public static void main(String[] args) {
//        System.out.print("Enter The No Of Students: ");
//        Scanner scanner = new Scanner(System.in);
//        int noOfStudents = scanner.nextInt();
//        scanner.nextLine();//consumes next line.
//        ArrayList<String> students = new ArrayList<>(noOfStudents);
//        //String nameOfStudent = scanner.nextLine();
//        for (int i=0; i < noOfStudents; i++){
//            System.out.print("Enter "+ (i+1)+ " Student Name: ");
//          students.add(scanner.nextLine());
//        }
//        //Printing the students name list using forEach method using lambda Expression.
//        System.out.println("Students Names Are: ");
//        students.forEach(names-> System.out.print(names+", "));
//        //Printing the students name list using forEach method using method reference.
//        System.out.println("\nStudents Names using Method ref:");
//        students.forEach(System.out::println);

        System.out.print("Enter The Number Of Students: ");
        Scanner scanner = new Scanner(System.in);
        int noOfStudents = scanner.nextInt();
        scanner.nextLine();
        ArrayList<TestEmployee> employee = new ArrayList<TestEmployee>(noOfStudents);
        for (int i=0; i < noOfStudents; i++){
            System.out.println("Enter "+ (i+1)+" Employee Name: ");
            String name= scanner.nextLine();
            System.out.println("Enter "+ (i+1)+" Employee ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();//consume new line.
            System.out.println("Enter "+ (i+1)+" Employee Company Name: ");
            String compName = scanner.nextLine();
            TestEmployee employee1 = new TestEmployee(name, id, compName);
            employee.add(employee1);
        }
        System.out.println("Employee Details are: ");
//        for (TestEmployee emp : employee){
//            System.out.println("Name: "+ emp.getEmpName());
//            System.out.println("Id: "+ emp.getEmpId());
//            System.out.println("Company Name: "+ emp.getCompanyName());
//            System.out.println();
//        }
        //employee.forEach(emp-> System.out.println(emp));// using lambda expression.
        //employee.forEach(System.out::println);// using method reference.
    }
}
