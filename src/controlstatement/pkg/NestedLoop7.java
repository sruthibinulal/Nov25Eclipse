package controlstatement.pkg;

public class NestedLoop7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int limit = 1;
		for(int i = 5;i>=limit;i--) {  // rows- outer
			for(int j = 1;j<=5;j++) {  // column - inner
				System.out.print(i);
			}
			System.out.println();

	}

}
}