package ClassObjects;
class Author{
	private String name;
	private String email;
	private char gender;
	
	public Author(String name, String email,char gender) {
		this.name = name;
		this.email = email;
		this.gender =  gender;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}
}
class Book{
	String name ;
	public Author author;
	double price ;
	int qtyInStock ;
	
	public Book(String name,Author author,double price,int qtyInStock ) {
		this.name = name;
		this.author = author;
		this.price = price;
		this.qtyInStock = qtyInStock;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQtyInStock() {
		return qtyInStock;
	}

	public void setQtyInStock(int qtyInStock) {
		this.qtyInStock = qtyInStock;
	}
	
}

public class Exercise3 {
	public static void main(String [] args) {
		Author a1 = new Author("Hruthik","Hruthik",'M');
		Book book = new Book("Life",a1,100.2,4) ;
		
		System.out.println("Book Name : "+book.getName());
		System.out.println("Book Price : "+book.getPrice());
		System.out.println("Book Quantity : "+book.getQtyInStock());
		
		System.out.println("Book Author : "+book.getAuthor().getName());
		System.out.println("Author Mail : "+book.getAuthor().getEmail());
		System.out.println("Gender : "+book.getAuthor().getGender());
		
	}
}
