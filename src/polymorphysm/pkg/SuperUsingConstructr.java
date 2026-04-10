package polymorphysm.pkg;

class Vehicles1{
	public Vehicles1() {
		System.out.println("Maxspeed is 120");
	}
	public Vehicles1(int maxspeed) {
		System.out.println(maxspeed);
	}
}

class Bus1 extends Vehicles1{
	public Bus1() {
		super(140);
		System.out.println("Maxspeed is 150");
	}
}
public class SuperUsingConstructr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bus1 ob = new Bus1();
		

	}

}
