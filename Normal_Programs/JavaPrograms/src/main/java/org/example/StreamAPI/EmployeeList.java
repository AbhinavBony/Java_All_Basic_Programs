package org.example.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class EmployeeList {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Leon", 35000, "I.T"),
        new Employee("Alice", 25000, "H.R"),
        new Employee("Nina", 45000, "H.R"),
        new Employee("Ashley", 40000, "I.T"),
        new Employee("Ada", 20000, "Admin"));


//       Stream<Employee> employeeStream = employeeList.stream();
//       employeeStream.forEach(System.out::println);// printing the data in stream format.
//        List<Double> salary = employeeList.stream().filter(s-> s.empSalary> 35000).map(p-> p.empSalary).toList();
//        System.out.println(salary); //Employee salary less than 35k.
//
//        List<String> employeeName = employeeList.stream().filter(e-> e.empSalary > 35000).map(n-> n.empName).toList();
//        System.out.println("Name of Employee Salary <35K are: "+ employeeName);

        // Grouping the elements by Department.
        Map<String, List<Employee>> empDepartment= employees.stream().collect(Collectors.groupingBy(Employee::getEmpDepartment));

        //print the grouped employees.
        empDepartment.forEach((dep, emp)-> {
            System.out.println("Department: "+ dep);
            emp.forEach(System.out::println);
        });

        // partitioning the employee by salary.
        Map<Boolean, List<Employee>>empSalary= employees.stream().collect(Collectors.partitioningBy(e-> e.getEmpSalary()> 30000));
        System.out.println("Employee with Salary > 30K");
        empSalary.get(true).forEach(System.out::println);
        System.out.println("Employee with Salary < 30K");
        empSalary.get(false).forEach(System.out::println);
    }
}
