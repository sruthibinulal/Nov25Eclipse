package inheritance.pkg;

class Animals{
	String colour;
	  
		public void eat() {
			System.out.println("Animal eating......");
		}
}

public class DogSingleInheritance extends Animals {
	
	String breed = "pug";
	
		public void sound() {
			System.out.println("Dog is barking.....");
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DogSingleInheritance dog = new DogSingleInheritance();
		
		System.out.println("Breed = "+dog.breed);
		System.out.println("colour = "+(dog.colour="black"));
		
		dog.sound();
		dog.eat();

	}

}
