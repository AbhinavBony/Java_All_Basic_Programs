import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ForEachMethod {
	public static void main(String[] args) {
		System.out.println("Enter The length of the list: ");
		Scanner sc = new Scanner(System.in);
		int length = sc.nextInt();
		ArrayList<Integer> list = new ArrayList<Integer>(length);
		
		for(int i=0 ; i < length; i++) {
			System.out.println("Enter The "+(i+1)+" value");
			list.add(sc.nextInt());
		}
		//printing the values by suing for each method using lambda expression.
		
//		System.out.println("------------Iterating by passing lambda expression--------------");
//		list.forEach(numbers-> System.out.print(numbers+" "));
		
		// Printing the values by using method reference.
		
		System.out.println("------------Iterating by passing method reference---------------");
		list.forEach(System.out::println);
	}
}
