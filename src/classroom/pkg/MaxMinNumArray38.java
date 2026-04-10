package classroom.pkg;

public class MaxMinNumArray38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {5,10,25,43,12,3};
		
		int max =arr[0];
		int min = arr[0];
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max = arr[i];
			}
			if(arr[i]<min) {
				min = arr[i];
			}
		}
			System.out.println("Maximum Number : "+max);
			System.out.println("Minimum number : "+min);
		

	}

}
