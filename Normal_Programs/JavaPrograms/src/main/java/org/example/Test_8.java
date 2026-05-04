package org.example;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Comparator.*;

class Student{
    private String studentName;
    private int studentRollNumber;
    private String studentDepartment;

    public Student(String studentName, int studentRollNumber, String studentDepartment) {
        this.studentName = studentName;
        this.studentRollNumber = studentRollNumber;
        this.studentDepartment = studentDepartment;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentRollNumber() {
        return studentRollNumber;
    }

    public void setStudentRollNumber(int studentRollNumber) {
        this.studentRollNumber = studentRollNumber;
    }

    public String getStudentDepartment() {
        return studentDepartment;
    }

    public void setStudentDepartment(String studentDepartment) {
        this.studentDepartment = studentDepartment;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", studentRollNumber=" + studentRollNumber +
                ", studentDepartment='" + studentDepartment + '\'' +
                '}';
    }
}
class EmployeeDetails{
    private String name;
    private int salary;
    private String department;
    private int age;
    private String gender;

    public EmployeeDetails(String name, int salary, String department, int age, String gender) {
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.age= age;
        this.gender= gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "EmployeeDetails{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}
public class Test_8 {
    public static void main(String[] args) {
        /*
        // Grouping by example in stream.
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Abhinav", 101, "Science"));
        studentList.add(new Student("Piyush Sharma", 126, "Commerce"));
        studentList.add(new Student("Shashwat Tripathi", 133, "Science"));
        studentList.add(new Student("Deepak", 111, "Commerce"));
        studentList.add(new Student("Jyoti", 142, "Arts"));

        // grouping students by there departments.
        Map<String, List<Student>> groupOfStudents =studentList.stream().collect(Collectors.groupingBy(Student::getStudentDepartment));

        //printing the students details by there department.
        groupOfStudents.forEach((department, list)-> {
            System.out.println("Department: "+ department);
            list.forEach(System.out::println);
        });
         */

        List<EmployeeDetails> employeeDetailsList = new ArrayList<>();
        employeeDetailsList.add(new EmployeeDetails("Abhinav", 35876, "I.T", 26, "Male"));
        employeeDetailsList.add(new EmployeeDetails("Shikha Singh", 25667, "Account", 25, "Female"));
        employeeDetailsList.add(new EmployeeDetails("Vikas", 45672, "I.T", 45, "Male"));
        employeeDetailsList.add(new EmployeeDetails("Nisha Tomar", 26776, "Account", 27, "Female"));
        employeeDetailsList.add(new EmployeeDetails("Chandan", 34556, "Asset Team", 26, "Male"));
        employeeDetailsList.add(new EmployeeDetails("Savita", 40000, "Marketing", 35, "Female"));

        // separating the employees on basis of salary.
        Map<Boolean, List<EmployeeDetails>> listOfEmployee = employeeDetailsList.stream().collect(Collectors.partitioningBy(e -> e.getSalary() > 30000));

        //printing the employees details.
        System.out.println("Employee's Salary above > 30K are: ");
        listOfEmployee.get(true).forEach(System.out::println);

        System.out.println("Employee's Salary below < 30K are: ");
        listOfEmployee.get(false).forEach(System.out::println);

        // finding minimum salary among employees.
        System.out.println("===================================");
        final Optional<EmployeeDetails> minimumSalary = employeeDetailsList.stream().min(Comparator.comparingInt(EmployeeDetails::getSalary));

        System.out.println("Minimum Salary employee details are: " + minimumSalary);// this will return the all the details of the minimum salary employee.
        minimumSalary.ifPresent(emp -> {
            System.out.println("Minimum Salary Of Employee is: " + emp.getSalary());
        });
        System.out.println("===================================");
        // finding maximum salary
        final Optional<EmployeeDetails> maximumSalary = employeeDetailsList.stream().max(Comparator.comparingInt(EmployeeDetails::getSalary));

        System.out.println("Maximum Salary employee details are: " + maximumSalary);// this will return the all the details of the maximum salary employee.

        maximumSalary.ifPresent(employee -> System.out.println("Maximum Salary Of employee is: " + employee.getSalary()));

        System.out.println("===================================");
        // grouping the employee by their gender.
        Map<String, List<EmployeeDetails>> groupEmployeeByGender = employeeDetailsList.stream().collect(Collectors.groupingBy(EmployeeDetails::getGender));

        // printing the employee by their gender.
        groupEmployeeByGender.forEach((gender, list)-> {
            System.out.println("Gender Of Employee: "+ gender);
            list.forEach(System.out::println);
        });
        System.out.println("===================================");
        // counting the number of male and female employees.

        Map<String, Long> countByGender=employeeDetailsList.stream().collect(Collectors.groupingBy(EmployeeDetails::getGender, Collectors.counting()));
        countByGender.forEach((gender, count)-> {
            System.out.println("Gender: "+ gender+"--> .Count: "+ count);
        });
        System.out.println("===================================");

    }
}
