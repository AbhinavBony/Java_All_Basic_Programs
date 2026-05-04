package org.example.Comparable_Comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Student_Comparator {
    private String name;
    private int age;

    public Student_Comparator(String name, int age) {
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
        return "name: "+ name+" Age: "+ age;
    }
    public static void main(String[] args) {
        List<Student_Comparator> list = new ArrayList<>();
        list.add(new Student_Comparator("Alice", 25));
        list.add(new Student_Comparator("Leon", 28));
        list.add(new Student_Comparator("Wesker", 22));
        list.add(new Student_Comparator("Krauser", 30));

        list.sort(new Comparator<Student_Comparator>() {
            @Override
            public int compare(Student_Comparator o1, Student_Comparator o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
        System.out.println("Sorted by Name: ");
        for (Student_Comparator student: list){
            System.out.println(student);
        }
        System.out.println("====================================");
        // sorted by lambda expression
        list.sort((p1, p2)-> p1.getName().compareTo(p2.getName()));
        //list.sort(Comparator.comparing(Student_Comparator::getName));
        System.out.println("Sorted by Name using lambda expression: ");
        for (Student_Comparator std: list){
            System.out.println(std);
        }
    }
}
