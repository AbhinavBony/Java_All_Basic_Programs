/*
class EmployeeDetails{
	String employeeName;
	int employeeAge;
	int employeeId;
	public EmployeeDetails(String employeeName, int age, int employeeId) {
		this.employeeName = employeeName;
		this.employeeAge = age;
		this.employeeId = employeeId;
	}
	@Override
	public String toString() {
		return "Employee Name: "+ employeeName+"\n"+ 
			   "Employee Age: "+ employeeAge+"\n"+
			   "EmployeeID: "+ employeeId+"\n";
	}
}
*/
class EmployeeDetails{
	String  companyName, employeeName;
	private int employeeID;
	private double employeeSalary;
	public EmployeeDetails(String employeeName, String companyName, int employeeID, double employeeSalary) {
		this.employeeName = employeeName;
		this.companyName = companyName;
		this.employeeID = employeeID;
		this.employeeSalary = employeeSalary;
	}
//	public int getEmployeeID() {
//		return employeeID;
//	}
//	public void setEmployeeID(int employeeID) {
//		this.employeeID = employeeID;
//	}
//	public double getEmployeeSalary() {
//		return employeeSalary;
//	}
//	public void setEmployeeSalary(double employeeSalary) {
//		this.employeeSalary = employeeSalary;
//	}
	public String toString() {
		return "CompanyName: "+ companyName+"\n"+ "EmployeeName: "+ employeeName+"\n"+ "EmployeeID: "+ employeeID +"\n"+ "Employee Salary: "+ employeeSalary; 
	
	}
}
public class Example_2 {
	public static void main(String[]args) {
//		EmployeeDetails emp1 = new EmployeeDetails("Abhinav Srivastava", 26, 776109);
//		System.out.println("1st Employee"+"\n"+emp1);
//		EmployeeDetails emp2 = new EmployeeDetails("Tushar Srivastava", 29, 55710);
//		System.out.println("2nd Employee"+"\n"+emp2);
		EmployeeDetails employee = new EmployeeDetails("TechMahindra", "Abhinav Srivastava", 776109, 35720.50);
		System.out.println(employee);
		// For the below code getters & setters are required for performing the task for private members
//		System.out.println("Employee Name: "+employee.employeeName);
//		System.out.println("Company Name: "+employee.companyName);
//		System.out.println("Employee ID: "+employee.employeeID);
//		System.out.println("Employee Salary: "+employee.employeeSalary);
	}
}
