package methodsandconstructor;

public class OddOrEven {
	public void findOddEven() {
		
	
	int num=100;     //instance method/non-static method
	String exp=(num%2==0)? "Even" : "Odd";
	System.out.println(num+" is "+exp);
	}
	public static void main(String[] args) {  //start
		// TODO Auto-generated method stub
		
		OddOrEven ob = new OddOrEven();  // object creation
		ob.findOddEven();
		

	}

}
 

                       //User defined Methods 