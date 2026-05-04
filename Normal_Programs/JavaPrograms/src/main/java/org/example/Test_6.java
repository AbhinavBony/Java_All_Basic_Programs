package org.example;

import java.util.Arrays;
class Array_Programs{
    public static void maximum_minimum_Elements(){
        int [] a = {2,5,7,1,9,10,3};
        // to find the maximum inside the array.
        System.out.println("Array is: "+ Arrays.toString(a));
        int max = a[0];
        for (int i=1; i < a.length; i++){
            if (a[i]> max){
                max= a[i];
            }
        }
        // to find the minimum inside the array.
        int min=a[0];
        for (int i=1; i < a.length; i++){
            if (a[i]< min){
                min= a[i];
            }
        }
        System.out.print("Maximum is: "+ max);
        System.out.print("\nMinimum is: "+ min);
    }
    public static void removeOfElement(){
        int [] a = {2,5,6,7,9,11};
        System.out.println("Original Array: "+ Arrays.toString(a));
        int indexToRemove = 2;
        int [] newArray = new int[a.length-1];
        for (int i=0, j=0; i < a.length; i++){
            if (i!=indexToRemove){
                newArray[j++]= a[i];
            }
        }
        System.out.println("Array After removing elements: "+ Arrays.toString(newArray));
    }
}
public class Test_6 {
    public static void main(String[] args) {
        //Array_Programs.maximum_minimum_Elements();
        Array_Programs.removeOfElement();
    }
}
