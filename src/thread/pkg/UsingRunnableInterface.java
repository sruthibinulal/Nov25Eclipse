package thread.pkg;

public class UsingRunnableInterface implements Runnable {
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Currently Working Thread is : "+Thread.currentThread().getName());
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		for(int obj = 1;obj<=10;obj++) {
			UsingRunnableInterface ob1 = new UsingRunnableInterface();
			
			Thread ob = new Thread(ob1);
			ob.start();
		}

	}

	
}
