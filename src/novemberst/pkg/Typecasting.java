package novemberst.pkg;

public class Typecasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		char letter = 'z';
		int num = letter;
		float value = num;
		
		System.out.println("letter ="+letter+"\nnum ="+num+"\nvalue ="+value);
		
		float res = 68.0f;
		int n = (int)res;
		char ele = (char)n;
		System.out.println(res+"\n"+n+"\n"+ele);
	}

}
