
public class Thread_Safe_String_Buffer_Builder {
	public static void main(String[] args) throws Exception{
//		StringBuilder sb = new StringBuilder();
//		
//		Thread t1 = new Thread(()-> {
//			for(int i=0; i < 1000; i++) {
//		sb.append("A");		
//			}	
//		});
//		
//		Thread t2 = new Thread(()->{
//			for(int i=0; i < 1000; i++) {
//			sb.append("A");	
//			}
//		});
//		
//		t1.start();
//		t2.start();
//		t1.join();
//		t2.join();
//		
//		System.out.println("String Bulider Length: "+ sb.toString().length());
		
		StringBuffer sb = new StringBuffer();
		
		Thread t1 = new Thread(()->{
			for(int i=0; i < 1000; i++) {
				sb.append("A");
			}
		});
		
		Thread t2 = new Thread(()->{
			for(int i=0; i < 1000; i++) {
				sb.append("A");	
			}
		});
		
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		
		System.out.println("String buffer length: "+ sb.toString().length());
	}
}
