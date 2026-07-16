package Assignment7;

public abstract class Compartment {
	public abstract String notice();
}

class FirstClass extends Compartment{
	public String notice() {
		return "This is the firstClass Compartment";
	}
}

class Ladies extends Compartment{
	public String notice() {
		return "This is the ladies Compartment";
	}
}

class General extends Compartment{
	public String notice() {
		return "This is the General Compartment";
	}
}

class Luggage extends Compartment{
	public String notice() {
		return "This is the luggage Compartment";
	}
}