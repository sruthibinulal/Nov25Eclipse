package polymorphysm.pkg;

class Birds{
	public void sound() {
		System.out.println("tweet ....tweeet....");
	}
}

class Duck extends Birds{
	public void sound() {
		System.out.println("Quack...Quack...");
	}
}

public class PolyOverRiding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Duck d = new Duck();
		d.sound();
		Birds b = new Duck(); // data binding
		b.sound();

	}

}
