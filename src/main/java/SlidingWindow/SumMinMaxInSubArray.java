package SlidingWindow;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IntSummaryStatistics;
import java.util.List;

public class SumMinMaxInSubArray {
	
	public static void findSumMinMaxInSubArrary(int[] arr,int k) {
		
		List<Integer> ll = new ArrayList<Integer>();
		int sum =0;
		for(int i=0;i<=arr.length-k;i++) {
			
			for(int j=i;j<k+i;j++) {
				ll.add(arr[j]);
			}
			
			IntSummaryStatistics res = ll.stream().mapToInt(Integer::intValue).summaryStatistics();
			int min = res.getMin();
			int max = res.getMax();
			sum += (max+min);
			ll.clear();
			
		}
		System.out.println("Sum Of Max&Min in SubArray: "+sum);
	}
	
	public static void findSumMinMaxInSubArraryWindow(int[] arr,int k) {
		int sum = 0;
		List<Integer> ll = new ArrayList<Integer>();
		for(int i=0;i<arr.length;i++) {
			ll.add(arr[i]);
			if(ll.size() == k) {
				IntSummaryStatistics res = ll.stream().mapToInt(Integer::intValue).summaryStatistics();
				int min = res.getMin();
				int max = res.getMax();
				sum += (max + min);
				ll.remove(0);
			}
			
		}
		System.out.println("Sum Of Max&Min in SubArray Optimized: "+sum);
		
	}
	
	public static void findSumMinMaxInSubArraryWindowOptimizedSolution(int[] arr,int k) {
		int n = arr.length;
		long sum =0;
		
		Deque<Integer> min = new ArrayDeque();
		Deque<Integer> max = new ArrayDeque<Integer>();
		
		for(int i=0;i<arr.length;i++) {
			
			// check current window for maximum dqeque
			while(!max.isEmpty() && max.peekFirst() <= i-k) {
				max.pollFirst();
			}
			// check the current window for maximum deque
			while(!min.isEmpty() && min.peekFirst() <= i-k) {
				min.pollFirst();
			}
			// compare store element with current element for finding the  maximum element
			while(!max.isEmpty() && arr[max.peekLast()] <= arr[i]) {
				max.pollLast();
			}
			// compare store element with current element for finding the minimum element
			while(!min.isEmpty() && arr[min.peekLast()] >= arr[i]) {
				min.pollLast();
			}
			
			// add the element in deque
			min.offerLast(i);
			max.offerLast(i);
			
			// once you find the window then calculate the sum
			if(i>= k-1) {
				int minElmt = arr[min.peekFirst()];
				int manElmt = arr[max.peekFirst()];
				
				sum += (minElmt + manElmt);
				
			}
			
		}
		
		System.out.println("Final Answer With Optimized Solution: "+sum);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,3,-1,7,0,3,-3,2};
		int k=4;
		
		//- Time Complexity: O((n-k+1) × k) = O(n × k)
		//- Space Complexity: O(k)
		//findSumMinMaxInSubArrary(arr,k);
		
		//- Time Complexity: O((n*k)
		//- Space Complexity: O(k)
		//findSumMinMaxInSubArraryWindow(arr,k);
		
		findSumMinMaxInSubArraryWindowOptimizedSolution(arr,k);

	}

}
