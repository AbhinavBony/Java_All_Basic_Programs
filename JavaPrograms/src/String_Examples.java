import java.util.Arrays;

class StringTest{
	public static void stringConcatinationMethod() {
		String s = "Abhinav";
		s=s.concat("Srivastava");
		//System.out.println(s);
		String s1 = "Abhinav" + "Srivastava";
		System.out.println(s1);// This Step does this in JVM String s1 = new(StringBuilder()).append("Abhinav").append("Srivastava").toString();
		String s2 = "Abhinav";
		String s3 = "Srivastava";
		String so = s2.concat(s3);
		System.out.println(so);
	}
	public static void stringEqualsMethod() {
		String s = "Abhinav";
		String s1 = "ABHINAV";
		String s2 = new String("ABHINAV");
		System.out.println(s.equals(s1));
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s1));
		System.out.println(s.equalsIgnoreCase(s2));
	}
	public static void subStringMethod() {
		String s = "Abhinav Srivastava";
		System.out.println("The Length of the String is: "+ s.length());
		String sub = s.substring(0, 7);
		String sub1 = s.substring(4);
		System.out.println(sub);
		System.out.println(sub1);
	}
	public static void splitMethod() {
		String s = "Abhinav Srivastava";
		int count=0;
		String [] str = s.split("\\s");// Split method uses the Regex Pattern tp perform the Spliting method.
		for(String words: str) {
			System.out.println(words);
		}
		System.out.println("Number of Words are: "+str.length);
		for(int i=0; i< s.length(); i++) {
			if(s.charAt(i)!=' ') {
				count++;
			}
		}
		System.out.println("The Number Of Alphabets are: "+ count);
	}
	public static void charAtMethod() {
		int count=0;
		String str = "Abhinav Srivastava";
		System.out.println("Original String: "+str+"\n"+"Length of the String is: "+ str.length());
		for(int i=0; i< str.length(); i++) {
			if(str.charAt(i)!=' ') {
			System.out.print(str.charAt(i)+",");
			count++;
		}
	}
		System.out.println("Number Of Alphabets are: "+ count);
//		String str = "Abhinav Srivastava";
//        System.out.println("Original String: "+str+"\n");
//        char [] ch = new char[str.length()];
//        for(int i=0; i< str.length(); i++) {
//        	if(str.charAt(i)!=' ') {
//        		ch[i]= str.charAt(i);
//        	}
//        }
//        System.out.print(Arrays.toString(ch));
}
	public static void compareToMethods() {
		String s= "Abhinav";
		String s1 = "Srivastava";
		String s2 = "ABHINAV";
		String s3= "AbhinavSrivastava";
		System.out.println(s.compareTo(s1));
		System.out.println(s.compareTo(s2));
		System.out.println(s.compareTo(s3));
	}
	public static void concatMethod() {
		String s1 = "Abhinav";
		String s2 = "Srivastava";
		String str = s1.concat(s2);
		System.out.println(str);
		String str1 = s1.concat(" ").concat(s2);
		System.out.println(str1);
		String s3 = "Hello world";
		String str2 = "Welcome Abhinav".concat(" ").concat(s3);
		System.out.println(str2);
	}
	public static void containsMethod() {
		String str = "Hello From java World";
		System.out.println(str.contains("Hello"));
		System.out.println(str.contains("java World"));
		System.out.println(str.contains("Hello from"));
		//System.out.println(str.contains('F'));
	}
	public static void formatMethod() {
		String str = String.format("%d", 1997);
		String str1 = String.format("%c", 'a');
		String str2 = String.format("%s", "Abhinav");
		String str3 = String.format("%f", 1997.101);
		String str4 = String.format("%x", 100);
		System.out.println(str);
		System.out.println(str1);
		System.out.println(str2);
		System.out.println(str3);
		System.out.println(str4);
	}
}
public class String_Examples {
	public static void main(String[] args) {
		//StringTest.stringConcatinationMethod();
		//StringTest.stringEqualsMethod();
		//StringTest.subStringMethod();
		//StringTest.splitMethod();
		//StringTest.charAtMethod();
		//StringTest.compareToMethods();
		//StringTest.concatMethod();
		//StringTest.containsMethod();
		StringTest.formatMethod();
	}
}
