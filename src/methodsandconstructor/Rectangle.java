package methodsandconstructor;

public class Rectangle {
	
	float l,b,area;
	
	public Rectangle() {
		
		l=3.4f;
		b= 5.9f;
		area=l*b;
		System.out.println("Area = "+area);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Rectangle r = new Rectangle();

	}

}
