package dataabstraction.pkg;

public class Car01 implements Vehicles01{
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car01 c = new Car01();
		c.starts();
		
		Vehicles01 v = new Car01();  // upcasting

	}

	@Override
	public void starts() {
		// TODO Auto-generated method stub
		System.out.println("Key Starts");
	}

}
