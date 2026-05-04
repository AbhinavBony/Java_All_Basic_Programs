package org.example.Practice_Problems;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class Employee{
    String name;
    String department;
    int age;
    int joiningYear;
    String gender;
    double salary;

    public Employee(String name, String department, int age, int joiningYear, String gender, double salary) {
        this.name = name;
        this.department = department;
        this.age = age;
        this.joiningYear = joiningYear;
        this.gender = gender;
        this.salary= salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public int getJoiningYear() {
        return joiningYear;
    }

    public void setJoiningYear(int joiningYear) {
        this.joiningYear = joiningYear;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", age=" + age +
                ", joiningYear=" + joiningYear +
                ", gender='" + gender + '\'' +
                ", salary=" + salary +
                '}';
    }
}
public class Example_1 {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John", "I.T", 37, 2019, "male", 35000));
        employees.add(new Employee("Sara", "I.T", 26, 2020, "female", 25000));
        employees.add(new Employee("Paul", "Marketing", 30, 2019, "male", 38000));
        employees.add(new Employee("Leon", "Marketing", 28, 2020, "male", 27000));
        employees.add(new Employee("Ashley", "I.T", 27, 2022, "female", 20000));
        employees.add(new Employee("Ada", "H.R", 28, 2020, "female", 30000));


        // Average Salary of the employee.

        double averageSalary =employees.stream().collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("The Average salary of the employees are: "+ averageSalary);
        System.out.println("======================================");

        // joined employee in specific year.
        int specificYear = 2020;
        List<Employee> employeeSpecificYear = employees.stream().filter(e-> e.getJoiningYear()==specificYear).toList();
        System.out.println("Employee Joined in "+ specificYear+" are: ");
        employeeSpecificYear.forEach(System.out::println);
        System.out.println("======================================");

        //Highest Salary Employee.

        Optional<Employee> highestSalary = employees.stream().max(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Highest Salary Employee is: "+ highestSalary);
        System.out.println("======================================");

        //Lowest salary.

        Optional<Employee>lowestSalary =employees.stream().min(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Lowest Salary Employee is: "+ lowestSalary);
        System.out.println("======================================");

        // 2nd Highest Salary.

        Optional<Employee> secondHighestEmployee=employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(1).findFirst();
        System.out.println("Employee with 2nd Highest salary is: "+ secondHighestEmployee);
        System.out.println("======================================");

        // 2nd lowest salary.

        Optional<Employee> secondLowestSalary =employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).skip(1).findFirst();
        System.out.println("Second Lowest salary Employee is: "+secondLowestSalary);
        System.out.println("======================================");

        // Grouping Employee by there department.
        Map<String, List<Employee>> employeeGroupedByDepartment =employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));

        employeeGroupedByDepartment.forEach((department, employeeName)-> {
            System.out.println("Department Name: "+ department);
            System.out.println("---------------------------");
            employeeName.forEach(System.out::println);
        });
        System.out.println("======================================");

        // grouping employee by gender.
        Map<String,List<Employee>> employeeGroupedByGender = employees.stream().collect(Collectors.groupingBy(Employee::getGender));

        employeeGroupedByGender.forEach((gender, employee)-> {
            System.out.println("Gender Of Employee: "+ gender);
            System.out.println("---------------------------");
            employee.forEach(System.out::println);
        });
        System.out.println("======================================");

        //Number of employee's in each department.

        Map<String, Long> countOfEmployeeByDepartment = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        countOfEmployeeByDepartment.forEach((department, count)-> {
            System.out.println("Department: "+ department+"--> "+ count);
        });
        System.out.println("======================================");

        // How many female and male employees are there.
        Map<String, Long> countByGender=employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));

        countByGender.forEach((gender, count)-> {
            System.out.println(gender+" --> "+ count);
        });
        System.out.println("======================================");

        // find the youngest employee.
        Optional<Employee> youngestEmployee = employees.stream().min(Comparator.comparingInt(Employee::getAge));
        //System.out.println("Youngest Employee is: "+ youngestEmployee);
        youngestEmployee.ifPresent(y-> System.out.println("Youngest Employee: "+ y));
        System.out.println("======================================");

        // finding minimum and maximum salary of the employee.

        Optional<Employee> minimumSalaryEmployee = employees.stream().min(Comparator.comparingDouble(Employee::getSalary));
        //System.out.println("Minimum Salary Employee is: "+ minimumSalaryEmployee);
        minimumSalaryEmployee.ifPresent(e-> System.out.print("Minimum Salary is: "+ e.getSalary()));
        System.out.println();
        Optional<Employee> maximumSalaryEmployee = employees.stream().max(Comparator.comparingDouble(Employee::getSalary));
        //System.out.println("Maximum Salary employee is: "+ maximumSalaryEmployee);
        maximumSalaryEmployee.ifPresent(e-> System.out.print("Maximum Salary is: "+ e.getSalary()));
        System.out.println();
        System.out.println("====================================");
        Map<Boolean, List<Employee>> partitioningBySalary =employees.stream().collect(Collectors.partitioningBy(emp-> emp.getSalary()>=30000));
        System.out.println("Employee having salary >= 30k: ");
        partitioningBySalary.get(true).forEach(System.out::println);
        System.out.println("Employee having salary <= 30k: ");
        partitioningBySalary.get(false).forEach(System.out::println);
        System.out.println("=========================================");


        List<Integer> list = Arrays.asList(45,42,12,55,36,19,77);
        System.out.print("Stream data: ");
        list.forEach(s-> System.out.print(s+" "));
        Stream<Integer> integerStream = list.stream().sorted();
        System.out.print("\nSorted Form: ");
        integerStream.forEach(s-> System.out.print(s+" "));
        System.out.println("\n===========================");
        System.out.println("Reverse Form Sorted: ");
        List<Integer>data = list.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(data);
        System.out.println("==============================");
        Optional<Integer>lowest = list.stream().sorted().skip(1).findFirst();
        lowest.ifPresent(s-> System.out.println("Second Lowest Number is: "+s));
        Optional<Integer> secondLargest=list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        secondLargest.ifPresent(s-> System.out.println("Second Largest Number is: "+ s));
        long count = list.stream().count();
        System.out.println(count);
        System.out.println("====================================");
        int sumOfAllValues = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum of all numbers are: "+ sumOfAllValues);

        //finding maximum in number list.
        Optional<Integer>minimumValue =list.stream().min(Comparator.naturalOrder());
        System.out.println("Minimum Value is: "+ minimumValue.get());
        Optional<Integer> maximumValue = list.stream().max(Comparator.naturalOrder());
        System.out.println("maximum Value is: "+ maximumValue.get());
        System.out.println("====================================");

        int sum = list.stream().reduce(0, Integer::sum);
        System.out.println("Sum of all numbers is: "+ sum);

        List<List<String>> listOfList= Arrays.asList(
                Arrays.asList("a", "b"),
                Arrays.asList("c", "d"),
                Arrays.asList("e", "f"),
                Arrays.asList("g", "h")
        );
        System.out.println("Each elements inside list are: ");
        listOfList.stream().flatMap(Collection::stream).map(String::toUpperCase).forEach(System.out::println);
    }
}

