package controlstatement.pkg;

public class ContinueNestedIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for (int i=1;i<=5;i++) {
			for(int j =1;j<=5;j++) {
		
			if(i==2 && j==2) {
				continue;
			}
			System.out.println(i+"   "+j);
	}

}
}
}