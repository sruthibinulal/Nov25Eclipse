package inheritance.pkg;
	
	class Birds{
		String colour;
		  
		public void fly() {
			System.out.println("Birds are Flying......");
		
	}
	}

public class PeacockSingleInheri extends Birds{
	
	String species = "indian";
	
	public void dance() {
		System.out.println("Peacock is dancing.....");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		PeacockSingleInheri p = new PeacockSingleInheri();
		System.out.println("Species = "+p.species);
		System.out.println("Colour = "+(p.colour ="Blue"));
		
		p.fly();
		p.dance();

	

}
	}
