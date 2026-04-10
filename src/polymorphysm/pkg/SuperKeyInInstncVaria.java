package polymorphysm.pkg;

class Vehicles{
	int maxspeed = 110;
}

class Bus extends Vehicles{
	int maxspeed = 160;
	public void display() {
		System.out.println("Speed :"+ super.maxspeed);
		System.out.println("Speed of Bus :"+ maxspeed);
	}
}
public class SuperKeyInInstncVaria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bus ob = new Bus();
		ob.display();

	}

}
