import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

class OTP{
	int length;
	public void generateOtp() {
		String numbers = "0123456789"; 
		System.out.println("Enter The Number Of Digits for OTP Generation");
		try {
		Scanner sc = new Scanner(System.in);
		Random randomNumber = new Random();
		this.length = sc.nextInt();
		char [] otp = new char[length];
		sc.close();
		if(length== 4 ||length==6) {
			for(int i=0; i< length; i++) {
				otp[i]= numbers.charAt(randomNumber.nextInt(numbers.length()));
			}
			System.out.print("OTP is: ");
			for(char OTP: otp) {
				System.out.print(OTP);
			}
		}
		else {
			System.out.println("Please enter a valid length either 4 or 6");
		}
		sc.close();
	}catch(Exception e) {
		System.out.println("Invalid Input Entered");
	}
  }
	public void generatePassword() {
		String small_words = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String capital_words = "abcdefghijklmnopqrstuvwxyz";
		String numbers = "0123456789";
		String special_characters = "@#$%&";
		String password = capital_words + small_words + numbers + special_characters;
		System.out.println("Enter The Length of password want to generate");
		try {
		Scanner sc = new Scanner(System.in);
		this.length = sc.nextInt();
		sc.close();
		Random rand = new Random();
		char[] randomPassword = new char[length];
		if(length==6 || length==8) {
			for(int i=0; i < length; i++) {
				randomPassword[i]= password.charAt(rand.nextInt(password.length()));
			}
			System.out.print("The Password is: ");
			for(char randPass: randomPassword)
			{
				System.out.print(randPass);
				}
			}else {
				System.out.println("Invalid Length Entered for Generating password");
			}
	}catch(Exception e) {
		System.out.println("Input MissMatch Error occured\nPlease enter a valid value.");
	}
  }
}
public class OTPGenerator {
	public static void main(String[] args) {
	OTP otp = new OTP();
	otp.generateOtp();
	otp.generatePassword();
	}
}
