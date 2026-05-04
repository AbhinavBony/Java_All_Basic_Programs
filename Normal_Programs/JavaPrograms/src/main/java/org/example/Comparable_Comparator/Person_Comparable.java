package org.example.Comparable_Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Person_Comparable implements Comparable<Person_Comparable>{
    private String name;
    private int age;

    public Person_Comparable(String name, int age) {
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
        return "name: "+ name+ " Age: "+ age;
    }
    public static void main(String[] args) {
        List<Person_Comparable> list = new ArrayList<>();
        list.add(new Person_Comparable("Alice", 25));
        list.add(new Person_Comparable("Leon", 28));
        list.add(new Person_Comparable("Wesker", 22));
        list.add(new Person_Comparable("Krauser", 30));

        Collections.sort(list);
        for (Person_Comparable person: list){
            System.out.println(person);
        }

    }

    @Override
    public int compareTo(Person_Comparable o) {
        return this.name.compareTo(o.name);
    }
}
