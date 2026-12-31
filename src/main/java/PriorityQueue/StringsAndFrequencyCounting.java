package PriorityQueue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class StringsAndFrequencyCounting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "AABCCCDDDEEEE";
		int k = 2;
		//Find:

		//1:Frequency of each character 
		//2:Top K most frequent characters 
		//3:First non-repeating character
		
		HashMap<Character, Integer> freqMap = new HashMap<Character, Integer>();
		
		int nonRepeatedCharIndx = -1;
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			freqMap.put(ch, freqMap.getOrDefault(ch, 0)+1);
			
			if(str.indexOf(ch)==str.lastIndexOf(ch) && nonRepeatedCharIndx==-1) {
				nonRepeatedCharIndx = i;
			}
		}
		
		//1:Frequency of each character  
		System.out.println("Character Frequency: "+freqMap);
		
		//2:First non-repeating character
		Character nonChar = nonRepeatedCharIndx==-1?null:str.charAt(nonRepeatedCharIndx);
		System.out.println("First Non Repeated Character: "+nonChar);
		
		//3:Top K most frequent characters
		List<Character> ll = new ArrayList<Character>(freqMap.keySet());
		
		ll.sort((c1,c2)->{
			
			int diff = freqMap.get(c2) - freqMap.get(c1);
			return diff;
			
		});
		
		System.out.println("Top K most frequent character : "+ll.subList(0, k));
		
		

	}

}
