package classroom.pkg;

public class CopyConstructer {
	 int num;

	      public CopyConstructer(int n) {
	        num = n;
	    }

	    
	    CopyConstructer(CopyConstructer obj) {
	        num = obj.num;
	    }

	    public void display() {
	        System.out.println("Number = " + num);
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  CopyConstructer ob1 = new CopyConstructer(10); 
	        CopyConstructer ob2 = new CopyConstructer(ob1); 

	        ob1.display();
	        ob2.display();

	}

}
