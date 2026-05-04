package org.DataStructure;

import java.util.*;

public class ArrayList_Example {
    public static void main(String[] args) {
       ArrayList numbers = new ArrayList();
       numbers.add(12);
       numbers.add(19);
       numbers.add(5);
       numbers.add(2);
       numbers.add(15);
        System.out.println("The List of Numbers is: "+ numbers);
        numbers.remove(Integer.valueOf(15));// this method use to remove element with index value.
        System.out.println("Updated List after data removal: "+ numbers);

        ArrayList names = new ArrayList(numbers);
        //names.addAll(numbers);
        names.add("Abhinav");
        names.add("Vikas");
        names.add("Gagan");
        names.add("Rajat");
        System.out.println("All Data print: "+ names);
        //names.remove("Vikas");
        boolean removal = (names.remove("vikas"))? true: false;
        System.out.println("Element removed or not?? "+removal);
        System.out.println("Updated list: "+ names);
        names.add(2, "Chandan");
        System.out.println("New list: "+ names);
    }
}
