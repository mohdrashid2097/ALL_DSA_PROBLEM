package systemDesign;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

public class CounterService {
	
	private final ConcurrentHashMap<String, LongAdder> counters = new ConcurrentHashMap();
	
	// Increments the count for the given key
    public void increment(String key) {
    	
    	counters.computeIfAbsent(key, k->new LongAdder()).increment();
    	
    	// Long implementation
//    	LongAdder adder = counters.get(key);
//    	if(adder == null) {
//    		LongAdder newAdder = new LongAdder();
//    		LongAdder existing = counters.putIfAbsent(key, newAdder);
//    		adder = (existing != null)?existing:newAdder;
//    	}
//    	adder.increment();
    }
    
 // Returns the current count for the given key (0 if not present)
    public long getCount(String key) {
    	return counters.get(key).sum();
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CounterService cs = new CounterService();
		for(int i=1;i<=10;i++) {
			cs.increment("user1");
		}
		
		System.out.println("Count: "+cs.getCount("user1"));
		

	}

}
