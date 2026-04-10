package thread.pkg;

class ThreadPro extends Thread{
	public void run() {
		for(int i = 1;i<=5;i++) {
			System.out.println("My Thread");
			try {
				Thread.sleep(1000);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
}
public class DemoThread {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ThreadPro t = new ThreadPro();
		t.start();
		
		for(int i = 1;i<=5;i++) {
			System.out.println("Main Thread");
			Thread.sleep(1000);
		}
		
	}

}
