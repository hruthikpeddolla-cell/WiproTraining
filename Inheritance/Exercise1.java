package Inheritance;
class Animal{
	public void eat() {
		System.out.println("Animal is Eating");
	}
	public void sleep() {
		System.out.println("Animal is Sleeping");
	}
}
class Bird extends Animal{
	public void eat() {
		System.out.println("Bird is Eating");
	}
	public void sleep() {
		System.out.println("Bird is Sleeping");
	}
	
	void fly() {
		System.out.println("Bird is Flying");
	}
}

public class Exercise1 {
	public static void main(String[] args) {
		Animal a = new Animal();
		System.out.println("Animal");
		a.eat();
		a.sleep();
		
		Bird b = new Bird();
		System.out.println("Bird");
		b.eat();
		b.sleep();
		b.fly();
	}
}


