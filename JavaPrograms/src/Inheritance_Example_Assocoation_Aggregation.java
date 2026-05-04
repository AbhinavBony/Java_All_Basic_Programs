class IT_Employee{
	double salary= 45854.89;	
}
class Programmer extends IT_Employee{// Single Inheritance.
	int bonus = 10000;
	double total = bonus + salary;
	public void display() {
		System.out.println("The Programmer has Salary of: "+ salary+ " and also receive bonus of: "+ bonus+"\nTotal employee is earning: "+ total);
	}
}
class Animal{ // Multilevel Inheritance.
	public void eat() {
		System.out.println("Dog can eat");
	}
}
class Dog extends Animal{
	public void bark() {
		System.out.println("Barking...");
	}
}
class BabyDog extends Dog{
	public void weep() {
		System.out.println("Weeping...");
	}
}
class GroundAnimal{
	public void eat() {
		System.out.println("Animal can eat...");
	}
}
class Cat extends GroundAnimal{
	public void meaow() {
		System.out.println("Meaowing....");
	}
}
class Cow extends GroundAnimal{
	public void mouu() {
		System.out.println("Mouuuuu....");
	}
}
class Goat extends GroundAnimal{
	public void meh() {
		System.out.println("Mehh....");
	}
}
// Aggregation example.

	class Address{
	String city,state,country;

	public Address(String city, String state, String country) {
		this.city = city;
		this.state = state;
		this.country = country;
	}
}
class CompanyEmployee{
	int empId;
	String empName;
	Address address;// Aggregation used and implemented also.
	public CompanyEmployee(int empId, String empName, Address address) {
		this.empId = empId;
		this.empName = empName;
		this.address = address;
	}
	void display() {
		System.out.println("Employee ID: "+ empId+"\nEmployee Name: "+ empName);
		System.out.println("Employee Country: "+ address.country+"\nEmployee State: "+ address.state+"\nEmployee City: "+ address.city);
	}
}
class Square{
	int sqaureArea(int side) {
		return side * side;
	}
}
class Rectangle{
	Square square;
	void rectangleArea(int length, int breadth) {
		System.out.println("Area of Rectangle: "+ (length * breadth));
		int result = square.sqaureArea(7);
		System.out.println(result);
	}
}
public class Inheritance_Example_Assocoation_Aggregation {
	public static void main(String[] args) {
//		Programmer p1 = new Programmer();
//		p1.display();
		
//		BabyDog dog = new BabyDog();
//		dog.eat();
//		dog.bark();
//		dog.weep();
		
//		Cow cow= new Cow();
//		cow.mouu();
//		cow.eat();
//		
//		Goat goat = new Goat();
//		goat.eat();
//		goat.meh();
		
//		Address emp1 = new Address("Greater Noida","Uttar Pradesh", "India");
//		Address emp2 = new Address("Indore","Madhya Pradesh", "India");
//		
//		CompanyEmployee e1 = new CompanyEmployee(776109, "Abhinav Srivastava", emp1);
//		CompanyEmployee e2 = new CompanyEmployee(879122, "Shalini Tiwari", emp2);
//		e1.display();
//		e2.display();
		
		Rectangle rec = new Rectangle();
		rec.rectangleArea(9, 4);
		Square sq = new Square();
		sq.sqaureArea(7);
	}
}
