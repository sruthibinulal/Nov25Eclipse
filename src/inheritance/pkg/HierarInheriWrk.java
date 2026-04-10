package inheritance.pkg;

class Fish{
	String colour;
	public void swim() {
		System.out.println("Fish is Swimming...");
	}
}

class Dolphin extends Fish{
	int age = 3;
	
	public void jump() {
		System.out.println("Dolphin is jumping..");
	}
}

class Shark extends Fish{
	String type = "Great White Shark";
	
	public void hunt() {
		System.out.println("The shark is hunting its prey...");
	}
}
public class HierarInheriWrk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dolphin dol = new Dolphin();
		System.out.println("Dolphin Colour = "+(dol.colour="Grey"));
		System.out.println("Age = "+dol.age);
		Shark sh =  new Shark();
		System.out.println("Shark Colour ="+(sh.colour="White"));
		System.out.println("Type = "+sh.type);
		dol.jump();
		dol.swim();
		sh.hunt();
		
		

	}

}
