package controlstatement.pkg;

public class NestedLoop12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int lim = 1 ;
		for(int k = 5;k>=lim;k--) {  
			for(int l = 1;l<=k;l++) {  
				System.out.print(k);	
			}
		System.out.println();


	}
	
	int limit = 5;
	for(int i = 1;i<=limit;i++) {  // rows- outer
		for(int j = 1;j<=i;j++) {  // column - inner
			System.out.print(i);
		}
		System.out.println();
	}

}
}
