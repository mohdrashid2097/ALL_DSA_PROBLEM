package systemDesign;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SlidingWindowRateLimiter {
	
	private static final int LIMIT = 100;
	private static final long WINDOW = 60_000;
	
	private final ConcurrentHashMap<String, Deque<Long>> requests = new ConcurrentHashMap<String, Deque<Long>>();
	
	public boolean allowRequest(String userId) {
		
		long now = System.currentTimeMillis();
		AtomicBoolean allowed = new AtomicBoolean(false);
		
		requests.compute(userId, (key, timestamps)->{
			
			// if a user is new then create a queue for that new user
			if(timestamps == null) {
				timestamps = new ArrayDeque<>();
			}
			
			// for existing user, remove expired requests
			while(!timestamps.isEmpty() && now - timestamps.peekFirst() >= WINDOW) {
				timestamps.peekFirst();
			}
			
			// check the limit for the current user
			if(timestamps.size() < LIMIT) {
				timestamps.offerLast(now);
				allowed.set(true);
			}
			
			return timestamps;
			
		});
		
		return allowed.get();
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SlidingWindowRateLimiter limiter = new SlidingWindowRateLimiter();
		
		for(int i=1;i<=105;i++) {
			boolean result = limiter.allowRequest("user1");
			System.out.println("Request " + i + " : " + result);
		}

	}

}
