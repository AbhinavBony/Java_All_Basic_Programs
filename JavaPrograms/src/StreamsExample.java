import java.util.ArrayList;
import java.util.*;
import java.util.List;
import java.util.stream.*;

public class StreamsExample {
	public static void main(String[] args) {
		System.out.println("Enter The Length of list: ");
		Scanner sc = new Scanner(System.in);
		int length = sc.nextInt();
		
		List<Integer> list = new ArrayList<Integer>(length);
		for(int i=0; i < length; i++) {
			System.out.print("Enter "+(i+1)+" value in list: ");
		list.add(sc.nextInt());	
		}
		Stream<Integer> streamData = list.stream();// converting the list to stream.
		System.out.println("Printing values with streams");
		list.forEach(n->System.out.print(n+" "));// printing the stream using lambda expression.
		
		Stream<Integer> sortedData = streamData.sorted();// sorted the data
		System.out.println("\nPrinting the sorted values with streams");
		sortedData.forEach(data->System.out.print(data+" "));// printing the sorted data in streams
		
		Stream<Integer> multiplyedData =list.stream().sorted().map(n-> n*2);
		System.out.println("\nPrinting the Sorted value after multiplying by 2");
		multiplyedData.forEach(data->System.out.print(data+" "));
	}
}
