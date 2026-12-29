package SlidingWindow;

import java.util.ArrayList;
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
		int j =0;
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
			j=i;
		}
		System.out.println("Sum Of Max&Min in SubArray Optimized: "+sum);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,3,-1,7,0,3,-3,2};
		int k=4;
		
		//- Time Complexity: O((n-k+1) × k) = O(n × k)
		//- Space Complexity: O(k)
		//findSumMinMaxInSubArrary(arr,k);
		
		//- Time Complexity: O((n)
		//- Space Complexity: O(k)
		findSumMinMaxInSubArraryWindow(arr,k);

	}

}
