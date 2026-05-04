class Test{
	// To refer current class Instance variable.
	int a,b;
	Test(int x, int y){
		this.a = x;
		this.b = y;
	}
	void display() {
		System.out.println("a= "+a+ " b= "+b);
	}
}
// To invoke the current class method.
class Test2{
	void display() {
		System.out.println("Inside the Display method");
		this.show();
	}
	void show() {
		System.out.println("Inside the Show Methods");
	}
}
// To invoke the current class constructor.
class Test3{
	int a,b;

	public Test3() {
		System.out.println("This is a default constructor");
	}

	public Test3(int a, int b) {
		this.a = a;
		this.b = b;
		System.out.println("This is a Parameterized Constructor");
		System.out.println("a= "+ a+ " b="+b);
	}	
}
//To pass the an argument in the method.
class Test4{
	int a,b;
	Test4(int a, int b){
		this.a=a;
		this.b=b;
	}
	void display(Test4 obj) {
		System.out.println("This method consists of Aruguments");
		System.out.println("a= "+ obj.a+" b= "+ obj.b);
	}
	void get() {
		display(this);
	}
}
class Test5{
	int a,b;
	Test5(int a, int b){
		this.a=a;
		this.b=b;
	}
	Test5 get() {
		return this;
	}
	void display() {
		System.out.println("a= "+a+" b= "+b);
	}
}
public class ThisMethodExample {
	public static void main(String[] args) {
//	Test obj = new Test(10, 20);
//	obj.display();
//	Test2 obj2 = new Test2();
//	obj2.display();
//  Test3 obj3 = new Test3(10,20);
//	Test4 obj4 = new Test4(10,20);
//	obj4.get();
	Test5 obj5 = new Test5(10,20);
	obj5.get().display();
	}
}
