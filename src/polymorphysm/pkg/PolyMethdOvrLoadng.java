package polymorphysm.pkg;


public class PolyMethdOvrLoadng {
	public void add() {
	int a=10,b=25,sum;
	sum = a+b;
	
	System.out.println("Sum = "+sum);

	}

	public void add(int a,float b) {
		
		float sum = a+b;
		System.out.println(sum);

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PolyMethdOvrLoadng ob = new PolyMethdOvrLoadng();
		ob.add(15,25.12f);
		
	}

}
