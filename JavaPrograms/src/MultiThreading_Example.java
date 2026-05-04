class MyThread extends Thread{
	public void run() {
		for(int i=0; i<= 20; i++) {
			System.out.println("I am My Thread with value: "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
class MyThread2 extends Thread{
	public void run() {
		for(int i=0; i<=20; i++) {
			System.out.println("I am Main Thread with value: "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
public class MultiThreading_Example {
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		t1.setPriority(Thread.MAX_PRIORITY);
		t1.start();
		
		MyThread2 t2 = new MyThread2();
		t2.setPriority(Thread.MIN_PRIORITY);
		t2.start();
	}

}
