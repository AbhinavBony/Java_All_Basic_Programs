class FirstClass{
	private String studentName;
	private int rollNumber;
	public String schoolName;
	
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public int getRollNumber() {
		return rollNumber;
	}
	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	@Override
	public String toString() {
		return "Student Details: [studentName=" + studentName + ", rollNumber=" + rollNumber + ", schoolName=" + schoolName
				+ "]";
	}
	
}
public class Encapsulation_Example {
	public static void main(String[] args) {
		FirstClass student1 = new FirstClass();
		student1.setStudentName("Abhinav Srivastava");
		student1.setRollNumber(1514331002);
		student1.setSchoolName("A.B.P.S");
		System.out.println(student1);
		
		FirstClass student2 = new FirstClass();
		student2.setStudentName("Ritul srivastava");
		student2.setRollNumber(151433155);
		student2.setSchoolName("D.A.V. Public School");
		System.out.println(student2);
	}
}
