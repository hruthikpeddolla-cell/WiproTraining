package Inheritance;

class Employee extends Person{
	double anualSalary;
	int YearStart;
	String NationalInsuranceNum;
	
	public Employee(String name,double anualSalary,int YearStart,String NationalInsuranceNum) {
		super(name);
		this.anualSalary = anualSalary;
		this.YearStart = YearStart;
		this.NationalInsuranceNum = NationalInsuranceNum;
		
	}

	public double getAnualSalary() {
		return anualSalary;
	}

	public void setAnualSalary(double anualSalary) {
		this.anualSalary = anualSalary;
	}

	public int getYearStart() {
		return YearStart;
	}

	public void setYearStart(int yearStart) {
		YearStart = yearStart;
	}

	public String getNationalInsuranceNum() {
		return NationalInsuranceNum;
	}

	public void setNationalInsuranceNum(String nationalInsuranceNum) {
		NationalInsuranceNum = nationalInsuranceNum;
	}
	
	
	
}
