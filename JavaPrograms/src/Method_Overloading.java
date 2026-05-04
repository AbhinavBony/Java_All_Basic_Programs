// Method overloading--Compile Time Polymorphism.
class AreaOfShapes{
	int length;
	int breadth;
	double radius;
	public void area(int length) {
		this.length=length;
		System.out.println("Area Of Sqaure is: "+ (length * length));
	}
	public void area(int length, int breadth) {
		this.length= length;
		this.breadth= breadth;
		System.out.println("Area Of Rectangle is: "+(length * breadth));
	}
	public void area(double radius) {
		this.radius= radius;
		System.out.println("Area Of circle is: "+(Math.PI * radius * radius));
	}
}
class Calculation{
//Method Overloading and type promotion.
	public static void sum(int a, long b) {System.out.println((a+b));}
	public static void sum(int a, char b) {System.out.println((a+b));}
}
class Method_Overloading {
	public static void main(String[] args) {
//	AreaOfShapes obj = new AreaOfShapes();
//	obj.area(7);
//	obj.area(9, 4);
//	obj.area(7.5);
		Calculation.sum(6,11);
		Calculation.sum(7, 'c');
	}
}
