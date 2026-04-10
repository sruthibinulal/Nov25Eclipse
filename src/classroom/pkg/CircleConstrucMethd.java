package classroom.pkg;

public class CircleConstrucMethd {
	double radius;
	public CircleConstrucMethd(double r) {
		radius=r;
	}
	
	public void display() {
	        double area = Math.PI * radius * radius;
	        System.out.println("Radius = " + radius);
	        System.out.println("Area = " + area);
	        System.out.println();
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		CircleConstrucMethd c1 = new CircleConstrucMethd(2.0);
        CircleConstrucMethd c2 = new CircleConstrucMethd(12);
        CircleConstrucMethd c3 = new CircleConstrucMethd(24);

        c1.display();
        c2.display();
        c3.display();
	}

}
