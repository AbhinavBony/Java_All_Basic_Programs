class StateBankOfIndia{
	double getRateOfInterest() {
		return 2.7; 
	}
}
class ICICIBank extends StateBankOfIndia{
	double getRateOfInterest() {
		return 6.78;
	}
}
class HDFCLimitedBank extends StateBankOfIndia {
	double getRateOfInterest() {
		return 7.5;
	}
}
class AxisBank extends StateBankOfIndia{
	double getRateOfInterest() {
		return 9;
	}
}
class Bike{
	public void run() {
		System.out.println("Normal Bike Runs At 60kmph");
	}
}
class SportsBike extends Bike{
	public void run() {
		System.out.println("Sports Bike Runs At 120kmph!!!");
	}
}
class People{
	public void display() {
		System.out.println("I am just a Person!!");
	}
}
class ClassStudent extends People{
	@Override
	public void display() {
		System.out.println("I am Student now!!!");
	}
}
class Teacher extends ClassStudent{
	@Override
	public void display() {
		System.out.println("I am teacher now!!!");
	}
}
public class Method_Overriding {
	public static void main(String[] args) {
//	StateBankOfIndia sbi = new StateBankOfIndia();
//	ICICIBank icici = new ICICIBank();
//	HDFCLimitedBank hdfc = new HDFCLimitedBank();
//	AxisBank axis = new AxisBank();
	// Run Time Polymorphism Achieved.
//	System.out.println("SBI ROI is: "+ sbi.getRateOfInterest());
//	System.out.println("ICICI ROI is: "+icici.getRateOfInterest() );
//	System.out.println("HDFC ROI is: "+ hdfc.getRateOfInterest());
//	System.out.println("Axis ROI is: "+ axis.getRateOfInterest());
		
	// Dynamic Method Dispatch.
		
	Bike b = new SportsBike();
	b.run();
	
	People p;
	p = new  ClassStudent();
	p.display();
	p= new Teacher();
	p.display();
	}
}
