package inheritance.pkg;

class Vehicles{
	String colour;
	
	public void drive() {
		System.out.println("Vehicle is driving...");
	}	
}

class Car extends Vehicles{
	String brand="Mahindra";
	
	public void race() {
		System.out.println("The Car is racing...");
			}
}

class SUV extends Car{
	String model="Thar";
	
	public void travel() {
		System.out.println("Travelling...");
	}
	
}
public class MultyLevelWrk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SUV s =new SUV();
		System.out.println("colour="+(s.colour="Red"));
		System.out.println(s.brand);
		System.out.println(s.model);
		s.drive();
		s.race();
		s.travel();
		

	}

}
