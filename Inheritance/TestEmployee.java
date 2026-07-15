package Inheritance;

public class TestEmployee {
	public static void main(String [] args) {
		Employee emp = new Employee("Hruthik",97384.56,2027,"QWERTYU");
		
		System.out.println("Employee Details :");
		System.out.println("Name :" +emp.getName());
		System.out.println("Salary :" +emp.getAnualSalary());
		System.out.println("Year :" +emp.getYearStart());
		System.out.println("National Insurance Number :" +emp.getNationalInsuranceNum());
		
	}
}
