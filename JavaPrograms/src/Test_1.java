import java.util.Scanner;

class OddEvenNumbers{
	public static void oddEvenNumbers() {
		System.out.println("Enter a Number to check odd or even");
		Scanner sc = new Scanner(System.in);
		int userInput = sc.nextInt();
		sc.close();
		String result = (userInput %2 ==0)?"Number is Even": "Number is Odd";
		System.out.println(result);
	}
	public static void rangeOfOddEvenNumbers() {
		System.out.println("Enter The Range between 1 to n to print all the Even Numbers");
		Scanner scanner = new Scanner(System.in);
		int numberRange = scanner.nextInt();
		scanner.close();
		int [] evenNumbers = new int[numberRange+1];
		int [] oddNumbers = new int[numberRange+1];
		System.out.println("Even numbers between 1 to "+ numberRange+" are: ");
		for(int i=1; i<=numberRange; i++) {
			if(i % 2==0) {
				//System.out.print(i+" ");
				evenNumbers[i]= i;
				System.out.print(evenNumbers[i]+" ");
			}
		}
		System.out.println();
		System.out.println("Odd Numbers between 1 to "+ numberRange+" are: ");
		for(int i=1; i<=numberRange; i++) {
			if(i % 2!=0) {
				//System.out.print(i+" ");
				oddNumbers[i]= i;
				System.out.print(oddNumbers[i]+" ");
			}
		}
	}
}
class PrimeNumbers{
	public static void primeNumberCheck() {
		System.out.println("Enter a number to check Prime Number");
		Scanner sc = new Scanner(System.in);
		int userInput = sc.nextInt();
		sc.close();
		int count=0;
		for(int i=1; i<=userInput; i++) {
			if(userInput % i==0) {
				count++;
			}
		}
		if(count == 2) {
		System.out.println("The Number: "+ userInput+ " is Prime.");	
		}else {
			System.out.println("The Number: "+ userInput+ " is Not Prime.");
		}
	}
	public static void primeNumberRange() {
		System.out.println("Enter The Range from 1 to N to print all the Prime Numbers");
		Scanner sc= new Scanner(System.in);
		int inputRange = sc.nextInt();
		sc.close();
		int [] primeNumbers = new int[inputRange+1];
		System.out.println("List of Prime numbers between 1 to "+ inputRange+" is: ");
		for(int i=1; i<=inputRange; i++) {
			int count=0;
			for(int j=1; j<=i; j++) {
				if(i % j==0) {
					count++;
				}
			}
			if(count==2) {
				//System.out.print(i+" ");
				primeNumbers[i]= i;
				System.out.print(primeNumbers[i]+" ");
			}
		}
	}
}
class PalindromeNumber{
	public static void palindromeNumberCheck() {
		System.out.println("Enter a Number to Check is it palindrome or not");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		int originalNumber = number;
		sc.close();
		System.out.println("Orginal Number is: "+ originalNumber);
		int temp=0, n;
		while(number>0) {
			n = number % 10;
			temp = (temp*10) + n;
			number = number / 10;
		}
		System.out.println("Reverse Number is: "+ temp);
		if(originalNumber==temp) {
			System.out.println("Hence its a Palindrome Number");
		}else {
			System.out.println("Hence its NOT a Palindrome Number");
		}
	}
}
class SumOfNumbers{
	public static void sumOfNumbers() {
		System.out.println("Enter the Number to find the Sum of the Numbers");
		Scanner sc = new Scanner(System.in);
		int userInput = sc.nextInt();
		sc.close();
		System.out.println("The Number is: "+ userInput);
		int temp=0, n;
		while(userInput>0) {
			n = userInput % 10;
			temp+= n;
			userInput = userInput /10;
		}
		System.out.print("Sum of each Numbers are: "+ temp);
	}
	public static void sumOfNaturalNumbers() {
		System.out.println("Enter The Range of Number to Find the sum of N natural numbers");
		Scanner sc = new Scanner(System.in);
		int range = sc.nextInt();
		sc.close();
		System.out.println("Sum of 1 to "+ range+" range is: ");
		int sum=0;
		for(int i=1; i<= range; i++) {
			sum+= i;
		}
		System.out.print(sum);
	}
}
class SwapNumbers{
	public static void swapOfnumbers() {
		int a = 9;
		int b= 5;
		System.out.println("Before Swapping: \na: "+a+"\nb: "+ b);
		int temp;
		temp= a;
		a=b;
		b=temp;
		System.out.println("After Swapping: \na: "+a+"\nb: "+b);
	}
}
class FibonacciSeries{
	public static void fibonacciSeriesNumbers() {
		System.out.println("Enter the Range To Print Fibonacci Series Numbers");
		Scanner sc = new Scanner(System.in);
		long range= sc.nextInt();
		sc.close();
		long n1=0, n2=1, temp,sum=0;
		System.out.print(n1+","+n2);
		while(range>0) {
			temp=n2;
			sum= n2+n1;
			n2=sum;
			n1=temp;
			range--;
			System.out.print(","+sum);
		}
	}
}
class StringPalindrome{
	public static void stringPalindrome() {
		System.out.println("Enter A String/Number To Check is it Palindrome Or Not?");
		Scanner sc = new Scanner(System.in);
		String userInput = sc.next();
		String originalInput = userInput;
		String revWord ="";
		sc.close();
		System.out.println("Original String: "+ originalInput);
		for(int i= userInput.length()-1; i>=0; i--) {
			revWord = revWord +userInput.charAt(i);
		}
		System.out.println("Reverse String: "+revWord);
		if(originalInput.equals(revWord)) {
			System.out.println("It is a Palindrome!!!");
		}else {
			System.out.println("It is NOT a Palindrome!!!");
		}
	}
}
class ArmStrongNumber{
	public static void armStrongNumber() {
		System.out.println("Enter a Number to check whether it is ArmStrong Number or not??");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		int temp= number;
		int count = 0;
		sc.close();
		while(temp>0) {
			temp = temp /10;
			count++;
		}
		
		temp=number;
		int sum=0;
		while(temp >0) {
			int n = temp % 10;
			sum+= Math.pow(n, count);
			temp= temp/10;
		}
		
		if(number==sum) {
			System.out.println("The Number: "+ number+" is a ArmStrong Number");
		}else {
			System.out.println("The Number: "+ number+" is NOT a ArmStrong Number");
		}
	}
}
public class Test_1{
	public static void main(String[] args) {
		//OddEvenNumbers.oddEvenNumbers();
		//OddEvenNumbers.rangeOfOddEvenNumbers();
		//PrimeNumbers.primeNumberCheck();
		//PrimeNumbers.primeNumberRange();
		//PalindromeNumber.palindromeNumberCheck();
		//SumOfNumbers.sumOfNumbers();
		//SumOfNumbers.sumOfNaturalNumbers();
		//SwapNumbers.swapOfnumbers();
		//FibonacciSeries.fibonacciSeriesNumbers();
		//StringPalindrome.stringPalindrome();
		//ArmStrongNumber.armStrongNumber();
	}
}
