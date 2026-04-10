package controlstatement.pkg;

public class NestedLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int limit = 5;
		for(int i = 1;i<=limit;i++) {  // rows- outer
			for(int j = 1;j<=i;j++) {  // column - inner
				System.out.print(i);
			}
			System.out.println();
		}
		
		
	}
	
}
