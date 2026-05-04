interface AreaOfShape{
	public int area(int length, int breadth);
}
interface PerimeterOfShape{
	public int perimeter(int length, int breadth);
}
class RectangleShape implements AreaOfShape, PerimeterOfShape{
// Multiple Inheritance achieved.
	@Override
	public int perimeter(int length, int breadth) {
		int perimeter = 2 * (length + breadth); 
		return perimeter;
	}

	@Override
	public int area(int length, int breadth) {
		int area =length * breadth;
		return area;
	}
}
public class Interface_Example {
	public static void main(String[] args) {
	RectangleShape rectangle = new RectangleShape();
	System.out.println(rectangle.perimeter(7, 5));
	System.out.println(rectangle.area(7, 5));
	}
}
