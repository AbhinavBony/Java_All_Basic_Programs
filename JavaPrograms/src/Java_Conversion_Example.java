class JavaConversion{
	public static void stringToInt() {
		// String to int.
		String s = "25.6";
		double i = Double.parseDouble(s);
		System.out.println(s + 100);
		System.out.println(i+ 100);
		//STring to Integer Object.
		String ss = "199";
		Integer ii = Integer.valueOf(s);
		System.out.println(100+ ss + 100);
		System.out.println(100+ ii + 100);
	}
	public static void intToString() {
		// int to String Conversion.
		int i = 199;
		String s = String.valueOf(i);
		System.out.println(i + 100);
		System.out.println(s + 100);
		
		// Integer To String Conversion.
		System.out.println("=====================");
		int I = 2024;
		String S = Integer.toString(I);
		System.out.println(I + 100);
		System.out.println(S + 100);
	}
	public static void intToBinary() {
		int i = 32;
		String s = Integer.toBinaryString(i);
		System.out.println(s);
	}
}
public class Java_Conversion_Example {
	public static void main(String[] args) {
		//JavaConversion.stringToInt();
		//JavaConversion.intToString();
		JavaConversion.intToBinary();
	}
}
