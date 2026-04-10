package exception.pkg;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {1,2,3,4,5,6};
		try {
			System.out.println(arr[8]);
		}
		catch (Exception e) {
			System.out.println(e);
		}
		for(int i = 0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
		
		
			
	}

}
