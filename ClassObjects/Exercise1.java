package ClassObjects;

class BoxClass{
	double width;
	double height;
	double depth;
	
	
	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getDepth() {
		return depth;
	}

	public void setDepth(double depth) {
		this.depth = depth;
	}


	double volume() {
		return width * height * depth ;
	}	
}

public class Exercise1 {
	public static void main(String [] args) {
		BoxClass b1 = new BoxClass();
		b1.setWidth(2.3);
		b1.setDepth(2.5);
		b1.setHeight(2.9);
		
		
		double volume = b1.volume();
		
		System.out.println("The volume is :"+ volume);
	}
}
