package arrayandstring.pkg;

public class MultiDimentionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declaration
		int arr[][]= new int[3][2];
		
		//initialization
		arr[0][0]=10;
		arr[0][1]=20;
		arr[1][0]=30;
		arr[1][1]=40;
		arr[2][0]=50;
		arr[2][1]=60;
	
		//random access
		System.out.println(arr[2][1]);
		
		//sequential access
		for(int r=0;r<3;r++) {
			for(int c=0;c<2;c++) {
				System.out.print(arr[r][c]+"\t");
			}
			System.out.println();
	
		}
		

	}

}
