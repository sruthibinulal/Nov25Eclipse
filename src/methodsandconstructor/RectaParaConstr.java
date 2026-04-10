package methodsandconstructor;

public class RectaParaConstr {
	float area;
	
	public RectaParaConstr(int l,int b) {
		area = l*b;
		System.out.println("Area of Rectangle = "+area);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RectaParaConstr rec = new RectaParaConstr(15,20);

	}

}
