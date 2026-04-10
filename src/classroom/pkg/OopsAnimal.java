package classroom.pkg;abstract class Animal {

    abstract void sound();
}

class Lion extends Animal {
    void sound() {
        System.out.println("Lion roars");
    }
}


class Tiger extends Animal {
    void sound() {
        System.out.println("Tiger growls");
    }
}

     

public class OopsAnimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Animal a;

	        a = new Lion();
	        a.sound();

	        a = new Tiger();
	        a.sound();
	    }
	}
	