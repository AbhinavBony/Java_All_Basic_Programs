package org.example.Comparable_Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeClass implements Comparable<EmployeeClass>{
    private String name;
    private int age;

    public EmployeeClass(String name, int age) {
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
    public String toString(){
        return "Name: "+ name+", Age: "+ age;
    }

    public static void main(String[] args) {
        List<EmployeeClass> list = new ArrayList<>();
        list.add(new EmployeeClass("Kevin", 32));
        list.add(new EmployeeClass("Alice", 29));
        list.add(new EmployeeClass("Bob", 28));

        Collections.sort(list);

        for (EmployeeClass employee:list){
            System.out.println(employee);
        }
    }

    @Override
    public int compareTo(EmployeeClass o) {
        return this.name.compareTo(o.getName());
    }
}
