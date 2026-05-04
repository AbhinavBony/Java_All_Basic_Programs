import java.util.*;

class Demo{
	public static void d1() {
		// To find the number of words & Alphabets in each word & in full sentence.
				String str = "hello from java world";
				System.out.println("The String is : "+ str);
				String [] words = str.split(" ");
				
				// separate words in sentences..
				System.out.println("The Words are: ");
				for(int i=0; i < words.length; i++) {
					System.out.println(words[i]);
				}
				
				// Total number Of Words.
				System.out.println("The total Number Of Words in complete sentence are : "+words.length );
				
				// printing the separate words who has even length.
				System.out.println("Even Length Words are: ");
				for(int i=0 ; i < words.length; i++) {
					if((words[i].length())% 2==0) {
						System.out.println(words[i]);
					}
				}
				
				// total number of characters in whole sentence including spaces.
				char [] characters = str.toCharArray();
				System.out.println("Total Characters including spaces are: "+ characters.length);
				
				// total number of characters in whole sentence without spaces.
				int wordCount=0;
				int spaces=0;
				for(int i=0; i < str.length(); i++) {
					if(str.charAt(i)!=' ') {
						wordCount++;
					}else if (str.charAt(i)==' ') {
						spaces++;
					}
				}
				System.out.println("Total Characters excluding Spaces: "+ wordCount);
				System.out.println("Total  Spaces in sentence: "+ spaces);
	}
	public static void d2() 
	{
		// Rearranging all the 0's to last.
		int [] arr = {1,0,2,0,0,3,0,1};
		System.out.println("Initial Array: "+ Arrays.toString(arr));
		int nonZero=0;
		for(int i=0 ; i < arr.length; i++) {
			if(arr[i]!=0) {
				int temp= arr[i];
				arr[i]= arr[nonZero];
				arr[nonZero]= temp;
				nonZero++;
			}
		}
		System.out.println("After 0's arranging: "+ Arrays.toString(arr));
	}
	public static void d3() {
		// reversing the character array by using two pointer method.
		char [] ch= {'a', 'b', 'h', 'i', 'n', 'a', 'v'};
		System.out.println("The orginal Array: "+ Arrays.toString(ch));
		// using two pointer method.
		char temp;
		int startIndex= 0;
		int endIndex=ch.length-1;
		while(startIndex < endIndex) {
			 temp = ch[startIndex];
			ch[startIndex]= ch[endIndex];
			ch[endIndex]= temp;
			startIndex++;
			endIndex--;
		}
		System.out.println("Reversed Array: "+ Arrays.toString(ch));
	}
	public static void otpGenerator() {
		// generate random OTP's of 4 digits.
		int length =4;
		Random random= new Random();
		int [] otp = new int[length];
		for(int i=0; i < otp.length; i++) {
			otp [i] = random.nextInt(10); 
		}
		System.out.print("OTP is: ");
		for(int randomOtp : otp) {
			System.out.print(randomOtp);
		}
	}
	public static void passwordGenerator() {
		String passCharacters  = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String numCharacters =  "0123456789";
		String symbols = "@#$%&!";
		String strongPassword = passCharacters + numCharacters + symbols;
		char [] password = new char[6];
		Random random = new Random();
		for(int i=0; i < password.length; i++) {
			password[i]= strongPassword.charAt(random.nextInt(strongPassword.length()));
		}
		System.out.print("Password is: ");
		for(char randomPass : password) {
			System.out.print(randomPass);
		}
	}
	public static void d4() {

		// to find the duplicate elements inside an array.
		int [] arr = {10,20,10,40,50,20,30,30};
		for(int i=0; i < arr.length; i++) {
			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					System.out.println(arr[i]);
				}
			}
		}
	}
	public static void guessTheWord() {
		String [] words = {"apple", "mango", "kiwi", "orange", "banana", "pineapple"};
		System.out.println("Guess The Fruit Name!!!\nYou Will Be Given Total 5 Attempts On every Wrong Guess!!");
		Random random = new Random();
		Scanner scanner = new Scanner(System.in);
		String wordToGuess = words[random.nextInt(words.length)];
		int attempts = 5;
		
		char [] guessedWord = new char[wordToGuess.length()];
		
		for(int i=0; i < wordToGuess.length(); i++) {
			guessedWord[i]= '-';
		}
		boolean found= false;
		while(attempts > 0) {
			System.out.println("Guess The Fruit: "+ new String(guessedWord));
			System.out.println("Enter a character to guess: ");
			char guess = scanner.next().toLowerCase().charAt(0);
			boolean wordFound= false;
			for(int i=0; i < guessedWord.length; i++) {
				if(wordToGuess.charAt(i)==guess) {
					guessedWord[i]= guess;
					wordFound= true;
				}
			}
			if(!wordFound) {
				attempts--;
				System.out.println("You have "+ attempts+" attempts Left!!");
			}
			if(new String(guessedWord).equals(wordToGuess)) {
				found=true;
				System.out.println(new String(guessedWord));
				break;
			}
		}
		if(found) {
			System.out.println("Congrats You Guessed The Word!!!");
		}else {
			System.out.println("Sorry Ran out of Attempts!!!\nThe Word was "+ wordToGuess);
		}
	}
}
public class Test_2 {
	public static void main(String[] args) {
		//Demo.d1();
		//Demo.d2();
		//Demo.d3();
		//Demo.otpGenerator();
		//Demo.passwordGenerator();
		//Demo.d4();
		Demo.guessTheWord();
	}
}
