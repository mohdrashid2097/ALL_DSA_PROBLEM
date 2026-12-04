package Iterator_MultiThreading_Java;

public class SharedResource {
	
	private volatile boolean running = true;
	
	//start processing the order
	public void startWork() {
		while(running) {
			System.out.println("Start processing the orders ...");
			
			try {
				Thread.sleep(1000);
			}
			catch(InterruptedException e) {
				Thread.currentThread().interrupt();
				break;
			}
		}
		System.out.println("Stop processing the orders ...");
	}
	
	// stop processing the orders
	public void stop() {
		System.out.println("Admin requested to stop processing the order...");
		running = false;
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		SharedResource resource = new SharedResource();
		
		Thread t1 = new Thread(()-> resource.startWork());
		Thread t2 = new Thread(()-> resource.stop());
		t1.start();
		Thread.sleep(3000);
		t2.start();

	}

}
