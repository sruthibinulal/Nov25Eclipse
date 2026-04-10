package dataabstraction.pkg;

abstract class Vehicles{
	public void sound() {
		System.out.println("Beep.. beep..");
	}
	public abstract void starts();
}
class Bike implements Vehicles01{
	@Override
	public void starts() {
		// TODO Auto-generated method stub
		System.out.println("Kick Starting.....");
	}

	public void sound() {
		// TODO Auto-generated method stub
		
	}
}

public class AbstractionClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike b = new Bike();
		b.starts();
		b.sound();

	}

}
