class ThisEx1{
	String name;
	int id;
	double salary;
	public ThisEx1(String name, int id, double salary) {
		this.name = name;// Normal use of this keyword.
		this.id = id;
		this.salary = salary;
	}
	
	void display() {
		System.out.println("Name is: "+ name+"\nID is: "+ id+"\nSalary is: "+ salary);
	}
}
class ThisEx2{
	String name;
	int empId;
	void employeeDetails(String name, int empId) {
		System.out.println("Employee Name is: "+ name +"\nEmployee Id: "+ empId);
	}
	void display() {
		System.out.println("Employee Details are Shown Below.");
		this.employeeDetails("Abhinav", 776109);// to invoke current class method.
	}
}
class ThisEx3{
	public ThisEx3() {
		System.out.println("I am default Constructor!!!!");
	}
	public ThisEx3(int a) {
		this();// Calling default constructor from parameterised constructor.
		System.out.println("I am a Parameterized Constructor with value of a: "+a);
	}
}
class ThisEx4{
	public ThisEx4() {
		this(25);// Calling parameterised constructor from default constructor.
		System.out.println("I am default Constructor!!!!");
	}
	public ThisEx4(int x) {
		System.out.println("I am a Parameterized Constructor with value of x: "+ x);
	}
}
public class ThisExample {
	public static void main(String[] args) {
//		ThisEx1 obj = new ThisEx1("Abhinav", 776109, 35067.75);
//		obj.display();
		
//		ThisEx2 obj2 = new ThisEx2();
//		obj2.display();
		
		//ThisEx3 obj3 = new ThisEx3(10);
		
		ThisEx4 obj4 = new ThisEx4();
	}
}
