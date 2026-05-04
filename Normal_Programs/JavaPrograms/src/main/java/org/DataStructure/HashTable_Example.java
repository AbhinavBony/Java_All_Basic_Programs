package org.DataStructure;

import java.util.Hashtable;

public class HashTable_Example {
    public static void main(String[] args) {
        Hashtable hs = new Hashtable();
        hs.put(1, 'c');
        hs.put(2, "Abhi");
        hs.put(3, "vikas");
        hs.put(4, 673);
        hs.put(5, 112.89342);
        hs.put(6, true);

        hs.put(8, 224.454f);
        System.out.println(hs);
    }
}
