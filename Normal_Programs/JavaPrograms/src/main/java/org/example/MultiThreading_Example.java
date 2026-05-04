package org.example;

public class MultiThreading_Example {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        Thread t1 = new Thread(()->{
            for (int i=0; i < 2000; i++){
                sb.append("A");
            }
        });
        Thread t2 = new Thread(()->{
            for (int i=0; i < 2000; i++){
                sb.append("B");
            }
        });

        // starting the thread.
        t1.start();
        t2.start();
        // joining the thread to wait for finishing the thread.
        try{
            t1.join();
            t2.join();
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("Length Of the String: "+ sb.toString().length());
    }
}
