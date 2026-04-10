package controlstatement.pkg;

public class NestedLoop11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int limit = 1 ;
		for(int i = 5;i>=limit;i--) {  
			for(int j = 1;j<=i;j++) {  
				System.out.print(i);
			}
			System.out.println();
		}
			int lim = 1 ;
			for(int k = 5;k>=lim;k--) {  
				for(int l = 1;l<=k;l++) {  
					System.out.print(k);	
				}
			System.out.println();

	}

}
}
