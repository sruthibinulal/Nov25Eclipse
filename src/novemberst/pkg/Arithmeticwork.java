package novemberst.pkg;

public class Arithmeticwork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num,x,y,z,a,b,c,q1,q2,q3,q4,q5;
		a = 50;
		b = 12;
		num = 60;
		c = 5;
		x = 12;
		y = 20;
		z = 10;
	
		q1=a % b;
		q2 = num/c;
		q3 = 4/2+8*4-(5+2)%3;
		q4 = x+z/x+(z%y)*(z-x);
		q5 = z/x+y*x-(y+x)%z;
		System.out.println("Q1 ="+q1+"\nQ2 = "+q2+"\nQ3 = "+q3+ "\nQ4 = "+q4+"\nQ5= "+q5);

	}

}
