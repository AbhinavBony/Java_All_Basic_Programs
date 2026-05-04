package org.example.Comparable_Comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Employee_Comparator {
    String name;
    int age;

    public Employee_Comparator(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Name: "+ name+", Age: "+ age;
    }

    public static void main(String[] args) {
        List<Employee_Comparator> list = new ArrayList<>();
        list.add(new Employee_Comparator("Martin", 27));
        list.add(new Employee_Comparator("Alex", 29));
        list.add(new Employee_Comparator("Bruce", 30));

        list.sort(Comparator.comparing(Employee_Comparator::getName));

        for (Employee_Comparator emp: list){
            System.out.println(emp);
        }
    }
}
