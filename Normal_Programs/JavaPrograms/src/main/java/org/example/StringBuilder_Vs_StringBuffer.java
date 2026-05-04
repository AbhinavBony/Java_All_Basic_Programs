package org.example;
class StringBuilderClass{
    public static void run(){
        StringBuilder sb = new StringBuilder();
        Thread t1 = new Thread(()-> {
            for (int i=0; i < 2000; i++){
                sb.append("A");
            }
        });
        Thread t2 = new Thread(()-> {
            for (int i=0; i < 2000; i++){
                sb.append("B");

            }
        });
        // Starting the thread.
        t1.start();
        t2.start();
        // Joining the thread.
        try{
            t1.join();
            t2.join();
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("String Builder Length: "+ sb.toString().length());
    }
}
class StringBufferClass{
    public static void run(){
        StringBuffer stringBuffer = new StringBuffer();
        Thread t1 = new Thread(()-> {
            for (int i=0; i < 2000; i++){
                stringBuffer.append("A");
            }
        });
        Thread t2 = new Thread(()-> {
            for (int i=0; i < 2000; i++){
                stringBuffer.append("B");

            }
        });
        // Starting the thread.
        t1.start();
        t2.start();
        // Joining the thread.
        try{
            t1.join();
            t2.join();
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("String Buffer Length: "+ stringBuffer.toString().length());
    }
}
public class StringBuilder_Vs_StringBuffer {
    public static void main(String[] args) {
        // StringBuilder is not Thread Safe as compare to StringBuffer.
        //StringBuilderClass.run();
        StringBufferClass.run();
    }
}
