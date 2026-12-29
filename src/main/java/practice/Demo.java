package practice;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		Runnable task = ()->{
			System.out.println("Thread Name:"+ Thread.currentThread());
		};
		
		Thread t = Thread.startVirtualThread(task);
		
		t.join();

	}

}
