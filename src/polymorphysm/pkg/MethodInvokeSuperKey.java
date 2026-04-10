package polymorphysm.pkg;

class Birds01{
	public void hasLegs() {
		System.out.println("Birds has 2 legs");
	}
}

class Parrot extends Birds01{
	public void hasLegs() {
		super.hasLegs();
		System.out.println("2 Legs");
	}
}
public class MethodInvokeSuperKey {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parrot ob = new Parrot();
		ob.hasLegs();
	}
}
