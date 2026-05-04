// Printing Different Star Pattern.
class StarPattern{
	public static void rightAngleTriangle() {
		// Left Right angle triangle.
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void mirroredRightAngleTriangle() {
		// Right right angle triangle.
		for(int i=1; i<=5; i++) {
			for(int j=4; j>=i; j--) {
				System.out.print(" ");
			}
			for(int k=1; k<=i; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void invertedRightAngleTriangle() {
		// Inverted Right angle triangle.
		for(int i=1; i<=5; i++) {
			for(int j=5; j>=i; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void doubleLeftSideTriangle() {
		// Left & Inverted left side right angle triangle.
		for(int i=1; i <= 5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		for(int k=1; k<=5; k++) {
			for(int l=4; l>=k; l--) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}
	public static void rectangleEmptyBox() {
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=5; j++) {
				if(i==2|| i==4 || j==2 || j==4) {
					System.out.print("*");
				}else {
					System.out.print("");
				}
			}
			System.out.println();
		}
	}
}
public class Example_3 {
public static void main(String[] args) {
	//StarPattern.rightAngleTriangle();
	//StarPattern.invertedRightAngleTriangle();
	//StarPattern.mirroredRightAngleTriangle();
	//StarPattern.doubleLeftSideTriangle();
	StarPattern.rectangleEmptyBox();
}
}
