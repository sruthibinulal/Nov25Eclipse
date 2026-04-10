package polymorphysm.pkg;
 
class Add{
	final public void add(int a,int b) {
		
	int sum= a+b;
	System.out.println(sum);
	}
}
public class FinalMethod  extends Add{
	
	public void sub(int a,int b) {
	int sub = a-b;
	System.out.println("Sub ="+sub);
	
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 Add ob = new Add();
	 ob.add(20,10);

	}

}
