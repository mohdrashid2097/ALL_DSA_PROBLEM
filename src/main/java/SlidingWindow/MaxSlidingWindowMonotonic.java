package SlidingWindow;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MaxSlidingWindowMonotonic {
	
	public static void maxSlidingWindow(int[] arr,int k) {
		int n = arr.length;
		Deque<Integer> max = new ArrayDeque<Integer>();
		
		int[] res = new int[n-k+1];
		int j=0;
		for(int i=0;i<arr.length;i++) {
			// check current window
			while(!max.isEmpty() && max.peekFirst() <= i-k) {
				max.pollFirst();
			}
			
			// compare current elemment with existing element for finding the max element
			while(!max.isEmpty() && arr[max.peekLast()] <= arr[i]) {
				max.pollLast();
			}
			
			// add the new element at the last 
			max.offerLast(i);
			
			// if we find the current window
			if(i>= k-1) {
				int maxElement = arr[max.peekFirst()];
				res[j++] = maxElement;
			}
		}
		System.out.println("maxSlidingWindow :"+Arrays.toString(res));
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,3,-1,-3,5,3,6,7}; 
		int k = 3;
		
		maxSlidingWindow(arr,k);
		//https://leetcode.com/problems/sliding-window-maximum/submissions/2228352576/

	}

}
