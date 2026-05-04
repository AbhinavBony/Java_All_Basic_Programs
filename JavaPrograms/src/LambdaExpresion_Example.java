@FunctionalInterface
interface Area{
	int areaOfRectangle(int length, int breadth);
}
interface Perimeter{
	double perimeterOfRectangle(double length, double breadth);
}
public class LambdaExpresion_Example{
	public static void main(String[] args) {
		Area obj = (int length, int breadth)->{return length * breadth;};
		System.out.println("Area of rectangle: "+obj.areaOfRectangle(10, 5 ));
		
		
		
		Perimeter obj2 = (double length, double breadth)-> {
			return(2 * (length+breadth));
		};
		System.out.println("Perimeter of Rectangle: "+obj2.perimeterOfRectangle(9,4));
	}
}
