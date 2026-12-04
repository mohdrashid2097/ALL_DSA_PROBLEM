package Iterator_MultiThreading_Java;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class AtomicUpdate {
	private static int count =0; 
	static ReentrantLock lock = new ReentrantLock();
	public synchronized static void counterWitSynchronized() {
		count++;
	}
	
	public static int getCount() {
		return count;
	}
	
	public static void counterWithReentrantLock() {
		lock.lock();
		try {
			count++;
		}
		finally {
			lock.unlock();
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AtomicInteger count = new AtomicInteger(1);
		for(int i=1;i<=10;i++) {
			//System.out.println("Atomic Update: "+count.getAndIncrement());
			//count.incrementAndGet();
		}
		
		
		// with synchronized keyword
		for(int i=0;i<10;i++) {
			counterWitSynchronized();
		}
		//System.out.println("Counter: "+getCount());
		
		// with reentrantLock
		for(int i=0;i<10;i++) {
			counterWithReentrantLock();
		}
		System.out.println("ReentrantLock Counter: "+getCount());
	}
}