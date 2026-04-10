package methodsandconstructor;

public class RectCopyConstr {
	
	int l=10,b=20,area;
	
	public RectCopyConstr() {
		
		area = l*b;				
		}
		
	public void display() {
		
		System.out.println("Area = "+area);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RectCopyConstr re = new RectCopyConstr();
		re.display();
		RectCopyConstr re1 = new RectCopyConstr();
		re1.display();
	}
}
