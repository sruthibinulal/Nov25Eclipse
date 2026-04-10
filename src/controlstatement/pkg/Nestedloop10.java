package controlstatement.pkg;

public class Nestedloop10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int limit = 5 ;
		for(int i = 1;i<=limit;i++) {  
			for(int j = 1;j<=i;j++) {  
				System.out.print("*");
			}
			System.out.println();
		}
			int lim = 5 ;
			for(int k = 1;k<=lim;k++) {  
				for(int l = 1;l<=k;l++) {  
					System.out.print("*");	
				}
			System.out.println();

	}

}
}
