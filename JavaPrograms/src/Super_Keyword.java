class Car{
	String color= "White";
	public void carDetail() {
		System.out.println("This is a Marauti 800 model with colour: "+ color);
	}
}
class EconomyCar extends Car{
	String color = "Blue";
	int topSpeed = 120;
	public void economyCarDetail() {
		System.out.println("This is Mahindra XUV700 Model Car with color: "+ color);
		System.out.println("The Top Speed of the Car is: "+ topSpeed);
		super.carDetail();
	}
}
class PersonDetail{
	String name;
	int personId;
	public PersonDetail(String name, int personId) {
		this.name = name;
		this.personId = personId;
	}
}
class CorprateEmp extends PersonDetail{
	double salary;
	String state;
	public CorprateEmp(String name, int personId, double salary, String state) {
		super(name, personId);
		this.salary = salary;
		this.state = state;
	}
	void displayDetails() {
		System.out.println("Name is: "+ name+"\nID is: "+ personId +"\nSalary is: "+ salary +"\nState of Person is: "+ state);
	}
}
class A{
	int id=65;
	String name= "A class";
	public void Adetails() {
		System.out.println("I am A class with details: "+"\nName is: "+ name+"\nID is: "+ id);
	}
}
class B extends A{
	int salary= 45900;
	String location= "Uttar Pradesh";
	public void Bdetails(int id, String name) {
		super.Adetails();
		System.out.println("I am B class with details: "+"\nName is: "+ name+"\nID is: "+ id+"\nSalary is: "+salary+"\nlocation is: "+ location);
	}
}
class Square1{
	int length;

	public Square1(int length) {
		this.length = length;
		System.out.println("Area of Square is: "+ (length * length));
	}
}
class Rectangle1 extends Square1{
	int breadth;
	
	public Rectangle1(int length, int breadth) {
		super(length);
		this.breadth=breadth;
		System.out.println("Area Of Reactangle is: "+ (length * breadth));
	}
	
}
public class Super_Keyword {
	public static void main(String[] args) {
//		EconomyCar ecar = new EconomyCar();
//		ecar.economyCarDetail();
		
//		CorprateEmp emp1 = new CorprateEmp("Abhinav Srivastava", 776109, 35678.89, "Uttar Pradesh");
//		emp1.displayDetails();
//		System.out.println("--------------------------------");
//		CorprateEmp emp2 = new CorprateEmp("Shashwat Tripathi", 114655, 25687.66, "Karnataka");
//		emp2.displayDetails();
		
//		B obj = new B();
//		obj.Bdetails(143, "Abhinav Srivastava");
		
		Rectangle1 rectangle = new Rectangle1(14, 7);
		
	}

}
