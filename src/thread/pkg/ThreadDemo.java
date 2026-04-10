package thread.pkg;

public class ThreadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t = Thread.currentThread();
		System.out.println("Current Thread : "+t);
		String t1= Thread.currentThread().getName();  //Thread name,Priority,Function Name
		System.out.println("Thread Name : "+t1);
		t.setName("My thread");
		System.out.println("New Thread : "+t);
		
		try {
			for(int i = 1;i<=5;i++) {
				System.out.println(i);
				Thread.sleep(1000);
			}
		}
		catch(Exception e) {
			System.out.println("Main Thread Exception");
		}
	}

}
