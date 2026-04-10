package controlstatement.pkg;

public class JumpStatementNestedIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		outer: for(int i = 1;i<=5;i++) {
					for(int j=1;j<=5;j++) {
						System.out.println(i+ "   "+j);
						if(i==2 && j==2) {
							break outer;
						}
					} 
		}

	}

}
