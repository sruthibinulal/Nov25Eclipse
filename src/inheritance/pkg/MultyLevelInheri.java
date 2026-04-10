package inheritance.pkg;

class Animal{
	String colour;
	  
		public void eat() {
			System.out.println("Animal eating......");
		}
}

	 class Dog extends Animal{
		String breed = "pug";

		public void sound() {
			System.out.println("Dog is barking.....");
	
		}
	 }
		class Puppy extends Dog{
			int age = 2;
			 public void hobby() {
				 System.out.println("Puppy is Playing");
			 }
		}


public class MultyLevelInheri {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Puppy d = new Puppy();
		System.out.println("Breed = "+d.breed);
		System.out.println("Colour = "+(d.colour="Black"));
		System.out.println("Age ="+d.age);
		d.eat();
		d.hobby();
		d.sound();
		
	}

}

