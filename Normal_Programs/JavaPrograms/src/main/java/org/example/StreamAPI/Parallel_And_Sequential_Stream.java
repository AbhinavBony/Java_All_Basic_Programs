package org.example.StreamAPI;

import java.util.Arrays;
import java.util.stream.LongStream;

public class Parallel_And_Sequential_Stream {
    public static void main(String[] args) {
        /*
        long[] longArray = new long[20000];
        for (int i=0; i < longArray.length; i++){
            longArray[i]= i+1;
        }

        // calculate sum of factorials using sequential stream.
        long startTime = System.currentTimeMillis();
        long sequentialStream= Arrays.stream(longArray).map(Parallel_And_Sequential_Stream::factorial).sum();
        long endTime = System.currentTimeMillis();
        System.out.println("Sequential Stream Sum of Factorial: "+ sequentialStream);
        System.out.println("Time taken to complete the sequential stream: "+ (endTime-startTime)+" ms");

        // calculate the sum of factorials using the parallel stream.
        startTime = System.currentTimeMillis();
        long parallelStream = Arrays.stream(longArray).parallel().map(Parallel_And_Sequential_Stream::factorial).sum();
        endTime= System.currentTimeMillis();
        System.out.println("Parallel Stream Sum Of Factorial is: "+ parallelStream);
        System.out.println("Time Take to Perform Parallel Operation is: "+ (endTime-startTime)+" ms");
    }
    public static long factorial(long number){
        return LongStream.rangeClosed(1,number).reduce(1, (a, b)-> a * b);

         */
        int [] array = new int[10000000];
        Arrays.fill(array, 2);

        //Calculating the sum of Square using sequential streams.
        long startTime = System.currentTimeMillis();
        int sequentialStream = Arrays.stream(array).map(n-> n * n).sum();
        long endTime = System.currentTimeMillis();
        System.out.println("Sum using Sequential Stream is:"+ sequentialStream);
        System.out.println("Time Taken to perform Sequential Stream is: "+ (endTime- startTime)+" ms");

        // Calculating the sum of square using parallel streams.
        startTime = System.currentTimeMillis();
        int parallelStream = Arrays.stream(array).parallel().map(n-> n * n).sum();
        endTime= System.currentTimeMillis();
        System.out.println("Sum using Parallel Stream is: "+ parallelStream);
        System.out.println("Time Taken to perform the Parallel Stream is: "+ (endTime-startTime)+ " ms");
    }
}
