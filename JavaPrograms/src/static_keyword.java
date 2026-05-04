class CollegeStudent{
	int rollNumber;
	String studentName;
	static String collegeName= "IMS Engineering College";// Use of static keyword in instance variable.
	public CollegeStudent(int rollNumber, String studentName) {
		this.rollNumber = rollNumber;
		this.studentName = studentName;
	}
	void display() {
		System.out.println("Student Name: "+ studentName +"\nRollNumber: "+ rollNumber+ "\nCollege Name: "+ collegeName);
	}
}
class CollegeStudentClass{
	int rollNumber;
	String studentName;
	static String collegeName= "ABESIT";
	public CollegeStudentClass(int rollNumber, String studentName) {
		this.rollNumber = rollNumber;
		this.studentName = studentName;
	}
	static void changeMethod() {// Use of static keyword for method and changing the static instance variable in static method.
		collegeName = "ABESEC";
	}
	void display() {
		System.out.println("Student Name: "+ studentName +"\nRollNumber: "+ rollNumber+ "\nCollege Name: "+ collegeName);
	}
}
class StaticTest{// use to static method.
	static int cube (int a){
		return a*a*a;
	}
}
public class static_keyword {
	public static void main(String[] args) {
//		CollegeStudent student1 = new CollegeStudent(15131002, "Abhinav Srivastava");
//		CollegeStudent student2 = new CollegeStudent(15131115, "Shashwat Tripathi");
//		student1.display();
//		student2.display();
		
//		CollegeStudentClass.changeMethod();
//		CollegeStudentClass student1 = new CollegeStudentClass(15131002, "Abhinav Srivastava");
//		CollegeStudentClass student2 = new CollegeStudentClass(15131115, "Shashwat Tripathi");
//		student1.display();
//		student2.display();
		
		int result = StaticTest.cube(5);
		System.out.println(result);
	}
}
