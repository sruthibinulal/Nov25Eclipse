package operators.pkg;

public class Bitwise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=16,b=17;
		int res= (a|b);
		System.out.println(res);
		
		int res2= (a&b);
		System.out.println(res2);
		
		int Xor = (a^b);
		System.out.println(Xor);
		
		int Compliment = (~a);
		int Compliment2 = (~b);
		System.out.println(Compliment);
		System.out.println(Compliment2);

	}

}
