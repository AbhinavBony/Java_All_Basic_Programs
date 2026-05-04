// Inheritance basics using Default methods and values.
/*
class Parent{
	int age= 50;
	public void display() {
		System.out.println("I am a Parent class method");
	}
}
class Child extends Parent{
     public void display(int age) {
		super.display();
		System.out.println("I am a Child class method");
		System.out.println("The Child age is: "+ age);
		System.out.println("The Parent Age is: "+ super.age);
	}
}

class A{
	int x;

	public A(int x) {
		this.x = x;
	}
}
class B extends A{
	int y;

	public B(int x, int y) {
		super(x);
		this.y = y;
	}
}
*/
class Person{
	String personName;

	public Person(String name) {
		this.personName = name;
	}
	public void display(){
		System.out.println("I am Person Class Method");
	}
}
class Student extends Person{
	int id;

	public Student(String name, int id) {
		super(name);
		this.id= id;
	}
	public void display() {
		System.out.println("I am Student Class Method");
		System.out.println("Student name is: "+ personName);
		System.out.println("Student rollNumber is: "+ id);
	}
}
class Employee extends Student{
	String companyName;
	int salary;
	public Employee(String name,int id, String companyName, int salary) {
		super(name, id);
		this.companyName = companyName;
		this.salary = salary;
	}
	public void display() {
		System.out.println("I am an employee class method");
		System.out.println("Employee Name is: "+ personName);
		System.out.println("Employee Company name is: "+ companyName);
		System.out.println("Employee Employee ID is: "+ id);
		System.out.println("Employee Salary is: "+ salary);
	}
}

class InhertitanceExample {
	public static void main(String[] args) {
		Student student = new Student("Abhinav Srivastava", 1002);
		student.display();
		Employee employee = new Employee("Abhinav Srivastava", 776109, "TechMahindra", 35000);
		employee.display();
	}
}
