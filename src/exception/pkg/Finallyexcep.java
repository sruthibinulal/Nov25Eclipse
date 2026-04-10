package exception.pkg;

public class Finallyexcep {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= null;
		try { 
			System.out.println(arr[9]);
		}
	catch(Exception e) {
		System.out.println(e);
	}
		finally {
			System.out.println("...Harry Potter.....!!!");
		}
	}	
}
