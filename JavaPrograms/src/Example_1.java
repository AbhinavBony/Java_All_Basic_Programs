import java.util.Scanner;

class SwappingNumber{
	public static void swappingWithoutThirdVariable(int a, int b) {
		System.out.println("Number Before Swapping");
		System.out.println("a: "+ a+" b: "+ b);
		a = a^b;
		b = a^b;
		a = a^b;
		System.out.println("Number After Swapping");
		System.out.println("a: "+ a+" b: "+ b);
	}
}
class Factorial{
	public static void factorialNumber(int number) {
		int fact = 1;
		if(number == 0 || number==1) {
			System.out.println("The Factroial for 1 or 0 is: "+fact);
		}
		
		if(number > 1) {
			System.out.print("The Factorial of Number "+ number+ " is: ");
			while(number >0) {
				fact = fact * number;
				number--;
			}
			System.out.print(fact);
		}
	}
}
class MultiplicationTable{
	public static void table(int number) {
		if(number <=0) {
			System.out.println("please Enter a Valid Number");
		}else {
			System.out.println("The Multiplication Table");
			for(int i=1; i <= 10; i++) {
				System.out.println(number+ " X "+ i+ "= "+ number*i);
			}
		}
	}
}
public class Example_1 {
	public static void main(String[]args) {
		Scanner scanner = new Scanner(System.in);
		/*
		System.out.println("Enter Two Numbers to Perform Swapping Operation");

		System.out.print("Enter 1st Number: ");
		int a = scanner.nextInt();
		System.out.print("Enter 2nd Number: ");
		int b = scanner.nextInt();
		SwappingNumber.swappingWithoutThirdVariable(a, b);
		
		System.out.println("Enter a number to find its Factrial");
		System.out.print("Enter Your Number: ");

		int userInput = scanner.nextInt();
		Factorial.factorialNumber(userInput);
		scanner.close();
		
		 System.out.println("Enter A number to print Its Multiplicaion Table");
		 int userInput = scanner.nextInt();
		 MultiplicationTable.table(userInput);
		 */
	}
}
