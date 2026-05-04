abstract class Shapes{
	public abstract void area();
	public abstract void perimeter();
}
class Rectangle2 extends Shapes{
	int length=14, breadth=6;
	public void area() {
		System.out.println("Rectangle Area: "+ (length * breadth));
	}
	public void perimeter() {
		System.out.println("Rectangle Perimeter: "+ (2* (length + breadth)));
	}
}
class Square2 extends Shapes{
	int side=7;
	public void area() {
		System.out.println("Square Area: "+ (side *side));
	}
	public void perimeter() {
		System.out.println("Square Perimeter: "+ (4 * side));
	}
}
abstract class bank{
	public abstract double getRateOfInterest();
}
class Xbank extends bank{
	public double getRateOfInterest() {
		return 5.9;
	}
}
class YBank extends bank{
	public double getRateOfInterest() {
		return 6.87;
	}
}
class ZBank extends bank{
	public double getRateOfInterest() {
		return 9.45;
	}
}
public class Abstraction_Example {
	public static void main(String[] args) {
	Shapes obj;
	obj = new Rectangle2();
	obj.area();
	obj.perimeter();
	
	obj = new Square2();
	obj.area();
	obj.perimeter();
	}
}
