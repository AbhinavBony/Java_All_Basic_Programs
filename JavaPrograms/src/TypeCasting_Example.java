class TypeCasting{
	public static void wideningTypeCasting() {
		// Widening type casting.
		int i= 45;
		char c = (char)i;
		long l = i;
		float f = l;
		double d = f;
		System.out.println("Before conversion: "+ i);
		System.out.println("After Conversion into long: "+ l);
		System.out.println("After Conversion into float: "+ f);
		System.out.println("After Conversion into double: "+ d);
		System.out.println("After Conversion into Character: "+ c);	
	}
	public static void narrowingTypeCasting() {
		// Narrow type casting example.
		double d = 166.57;
		float f = (float) d;
		long l = (long) f;
		int i = (int) l;
		char c = (char) i;
		short s = (short) c;
		byte b = (byte) s;
		System.out.println("Before Conversion Double Value: "+ d);
		System.out.println("After Conversion float: "+ f);
		System.out.println("After Conversion long: "+ l);
		System.out.println("After Conversion int: "+ i);
		System.out.println("After Conversion character: "+ c);
		System.out.println("After Conversion short: "+ s);
		System.out.println("After Conversion byte: "+ b);
	}
}
public class TypeCasting_Example {
	public static void main(String[] args) {
	//TypeCasting.wideningTypeCasting();
	TypeCasting.narrowingTypeCasting();
	}
}
