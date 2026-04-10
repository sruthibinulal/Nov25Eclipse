package arrayandstring.pkg;

public class SingleDimentionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int mark1=10;
		int mark2= 20;
		 System.out.println(mark1+"  "+mark2);
		
		//Array declaration
		 int marks[] = new int[5];
		 
		 //Array initialization
		 marks[0]=10;
		 marks[1]=20;
		 marks[2]=30;
		 marks[3]=40;
		 marks[4]=50;
		 
		 System.out.println(marks[2]);
		 
		 for(int i =0;i<5;i++) {
			 System.out.println(marks[i]);
		 }

	}

}
