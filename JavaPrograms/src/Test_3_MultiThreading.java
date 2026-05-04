import java.util.Scanner;

class RunnableThread1 implements Runnable{
	public void run() {
		for(int i=0; i <=30; i++) {
			System.out.println("Runnable Thread1: "+ i);
		}
	}
}
class RunnableThread2 implements Runnable{
	public void run() {
		for(char c ='a'; c < 'z'; c++) {
			System.out.println("Runnable Thread2: "+ c);
		}
	}
}
class MainClass implements Runnable{
	public void run() {
		
	}
	public void calculationFunction() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number");
		int num1 = sc.nextInt();
		System.out.println("Enter 2nd number");
		int num2 = sc.nextInt();
		int result = num1+ num2;
		
	}
}
class CarThread implements Runnable{
	 public void run() {
		try {
			System.out.println(Thread.currentThread().getName()+" has enetered the Parking Lot!!!");
			Thread.sleep(2000);
			synchronized(this) {
				System.out.println(Thread.currentThread().getName()+" get into the car!!!");
				Thread.sleep(2000);
				System.out.println(Thread.currentThread().getName()+" started driving the car!!!");
				Thread.sleep(2000);
				System.out.println(Thread.currentThread().getName()+" returned and again parked the car!!!");	
			}
			
		}catch(Exception e) {
			System.out.println("Some Problem Occured!!!");
		}
	}
}class Library implements Runnable{
	String res1 = new String("JAVA");
	String res2 = new String("PYTHON");
	String res3 = new String ("SQL");
	
	public void run() {
	
		String name = Thread.currentThread().getName();
		if(name.equals("Student 1")) {
			try {
				Thread.sleep(2000);
				synchronized(res1) {
					System.out.println("Student 1 has accessed "+ res1);
					Thread.sleep(2000);
					synchronized (res2) {
						System.out.println("Student 1 has accessed "+ res2);
						Thread.sleep(2000);
						synchronized(res3) {
							System.out.println("Student 1 has accessed "+ res3);
							Thread.sleep(2000);
						}
					}
				}
				
			}catch (Exception e) {
				
			}
		}else {
			try {
				Thread.sleep(2000);
				synchronized(res1) {
					System.out.println("Student 2 has accessed "+ res1);
					Thread.sleep(2000);
					synchronized (res2) {
						System.out.println("Student 2 has accessed "+ res2);
						Thread.sleep(2000);
						synchronized(res3) {
							System.out.println("Student 2 has accessed "+ res3);
							Thread.sleep(2000);
						}
						}
				}
			}catch (Exception e ) {
				
			}
			
		}
	}
}
			
public class Test_3_MultiThreading {
	public static void main(String[] args) {
		Library lib = new Library();
		
		Thread t1 = new Thread(lib);
		Thread t2 = new Thread(lib);
		
		t1.setName("Student 1");
		t2.setName("Student 2");
		
		t1.start();
		t2.start();
		
//		CarThread car = new CarThread();
//		Thread t1 = new Thread(car);
//		Thread t2 = new Thread(car);
//		Thread t3 = new Thread(car);
//		
//		t1.setName("SON-1");
//		t2.setName("SON-2");
//		t3.setName("SON-3");
//		
//		t1.start();
//		t2.start();
//		t3.start();
//	System.out.println("My Main thread Details");
//	Thread mainThread = new Thread();
//	System.out.println("Name of main thread: "+mainThread.getName());
//	System.out.println("Main Thread ID: "+mainThread.getId());
//	System.out.println("Main Thread priority: "+mainThread.getPriority());
//	System.out.println("Main Thread State: "+mainThread.getState());
//	System.out.println("Thread is alive or not: "+ mainThread.isAlive());
//		System.out.println("Main Thread Name: "+ Thread.currentThread().getName());
//		RunnableThread1 rt1 = new RunnableThread1();
//		Thread t1= new Thread(rt1);
//		t1.setName("Runnable Thread 1");
//		RunnableThread2 rt2 = new RunnableThread2();
//		Thread t2 = new Thread(rt2);
//		t2.setName("Runnable Thread 2");
//		t1.start();
//		t2.start();
//		String r1Name = t1.getName();
//		String r2Name= t2.getName();
//		System.out.println(r1Name);
//		System.out.println(r2Name);
	}
}
