package inheritance.pkg;

class Animals1{
	String colour;
	
	public void eat() {
		System.out.println("Animal is eating...");
	}
}

class Dog1 extends Animals{
	String breed="Pug";
			
			public void bark() {
			System.out.println("Dog is barking..");
	}
	
}

class Cat extends Animals{
	int age = 2;
	 public void sleep() {
		 System.out.println("Cat is sleeping...");
	 }
}
public class HierarInheri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog1 d = new Dog1();
		Cat c = new Cat();
		System.out.println("Dog Colour  = "+(d.colour = "Brown"));
		System.out.println("Cat Age = "+c.age);
		System.out.println("Dog Breed = "+d.breed);
		System.out.println("Cat Colour = "+(c.colour="White"));
		d.bark();
		c.sleep();
		d.eat();

	}

}
