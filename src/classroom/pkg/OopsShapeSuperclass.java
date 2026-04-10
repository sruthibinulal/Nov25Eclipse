package classroom.pkg;

abstract class Shapes {
    abstract double area();
}

class Triangle extends Shapes {
    double base = 15;
    double height = 6;

    double area() {
        return 0.5 * base * height;
    }
}

class Circle extends Shapes {
    double r = 7;

    double area() {
        return 3.14 * r * r;
    }
}

class Rectangle extends Shapes {
    double l = 10;
    double w = 5;

    double area() {
        return l * w;
    }
   }


public class OopsShapeSuperclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Shapes s;

        s = new Triangle();
        System.out.println("Triangle Area: " + s.area());

        s = new Circle();
        System.out.println("Circle Area: " + s.area());

        s = new Rectangle();
        System.out.println("Rectangle Area: " + s.area());
    }
}

	