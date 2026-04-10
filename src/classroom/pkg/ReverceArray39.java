package classroom.pkg;

public class ReverceArray39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {2,4,6,8,10,12,14,16};
		int start = 0;
		int end  = arr.length-1;
		
		while(end>start) {
			int temp = arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
			
		}
		System.out.print("Reverse Array : ");
		for(int data : arr) {
			System.out.print(data+"  ");
		}
	}

}
