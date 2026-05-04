package org.example;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Employee{
    private String employeeName;
    private int employeeId;
    private double  employeeSalary;

    public Employee(String employeeName, int employeeId, double employeeSalary) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.employeeSalary = employeeSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

//    @Override
//    public String toString() {
//        return "Employee{" +
//                "employeeName=" + Arrays.toString(employeeName) +
//                "\nemployeeId=" + Arrays.toString(employeeId) +
//                "\nemployeeSalary=" + Arrays.toString(employeeSalary) +
//                '}';
//    }
}
public class Test_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The Number Of Employees: ");
        int noOfEmployee = scanner.nextInt();
        scanner.nextLine();// consume Extra line.
        ArrayList<Employee> employees = new ArrayList<>(noOfEmployee);
        for (int i=0; i < noOfEmployee; i++){
            System.out.print("Name of "+ (i+1)+ " Employee: ");
            String name = scanner.nextLine();
            System.out.print("EmployeeID of "+ (i+1)+ " Employee: ");
            int id = scanner.nextInt();
            scanner.nextLine();//consume extra line.
            System.out.print("Salary of "+ (i+1)+ " Employee: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();//consumes extra line.
            //employees.add(new Employee(new String[]{name}, new int[]{id}, new double[]{salary}));
            Employee employee = new Employee(name, id, salary);
            employees.add(employee);
        }
        System.out.println("Employee Details are: ");
        for (Employee companyEmployee: employees){
            System.out.println("Name: "+ companyEmployee.getEmployeeName());
            System.out.println("EmployeeId: "+ companyEmployee.getEmployeeId());
            System.out.println("Employee Salary: "+ companyEmployee.getEmployeeSalary());
            System.out.println();
        }
    }
}
