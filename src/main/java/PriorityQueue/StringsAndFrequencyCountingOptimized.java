package PriorityQueue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class StringsAndFrequencyCountingOptimized {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "AABCCCDDDEEEE";
		int k = 2;
		//Find:

		//1:Frequency of each character 
		//2:First non-repeating character
		//3:Top K most frequent characters 
		
		
		//1:Frequency of each character
		Map<Character, Integer> freqMap = new HashMap<Character, Integer>();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			freqMap.put(ch, freqMap.getOrDefault(ch, 0)+1);
		}
		System.out.println("Frequency of each character : "+freqMap);
		
		//First non-repeating character
		Character nonRepeaterChar = null;
		for(Map.Entry<Character, Integer> entry:freqMap.entrySet()) {
			if(entry.getValue() == 1) {
				nonRepeaterChar = entry.getKey();
				break;
			}
		}
		
		System.out.println("First non-repeating character: "+nonRepeaterChar);
		
		//3:Top K most frequent characters
		
		// creating miniheap so that we can sort element from lower freq to higher freq
		PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>((a,b)->{
			// Min Heap: lower frequency comes first
			int diff = Integer.compare(a.getValue(), b.getValue());
			if(diff != 0) {
				return diff;
			}
			
			
			// For equal frequencies, alphabetically larger
            // character comes first (gets removed first).
			return b.getKey().compareTo(a.getKey());
			
			//return diff;
		});
		
		for(Map.Entry<Character, Integer> entry:freqMap.entrySet()) {
			pq.add(entry);
			
			if(pq.size()>k) {
				pq.poll();
			}
		}
		
		System.out.println(pq);
		// Extract Top K characters
		List<Map.Entry<Character,Integer>> ll = new ArrayList<>();
		
		while(!pq.isEmpty()) {
			ll.add(pq.poll());
		}
		
		// Sort by frequency descending.
        // For equal frequencies, alphabetical ascending.
		ll.sort((a,b)->{
			int diff = b.getValue() - a.getValue();
			if(diff != 0) {
				return diff;
			}
			
			return a.getKey().compareTo(b.getKey());
		});
		
		System.out.println("Top K Character with freq: "+ll);
	
	}

}
