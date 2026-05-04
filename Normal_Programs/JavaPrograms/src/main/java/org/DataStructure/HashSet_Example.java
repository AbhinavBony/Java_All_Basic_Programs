package org.DataStructure;

import java.util.HashSet;

public class HashSet_Example {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(23);
        hs.add("Abhinav");
        hs.add('z');
        hs.add(45.8771);
        hs.add(null);
        hs.add("Abhinav");
        System.out.println(hs);
    }
}
