package Arrays;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SumOfSubarrayMinimums {
	
	public static void bruteForceMethod(int[] arr) {
		int ans = 0;
		int totalSum=0;
		List<Integer> ll2 = new ArrayList();
		for(int i=0;i<arr.length;i++) {
			
			for(int j=i;j<arr.length;j++) {
				ll2.add(arr[j]);
				
				//  ll2.sort(Comparator.naturalOrder());
				// int  min = ll2.get(0);
				
				int min = ll2.stream().mapToInt(Integer::intValue).min().orElseThrow(); 
				totalSum += min;
			}
			ll2.clear();
			
		}
		System.out.println("Sum Of Subarray Minimum: "+totalSum);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Given an array of integers arr, find the sum of min(b), where b ranges over every (contiguous) subarray of arr. 
		//Since the answer may be large, return the answer modulo 109 + 7.
		
		//Explanation: 
		//Sub arrays are [3], [1], [2], [4], [3,1], [1,2], [2,4], [3,1,2], [1,2,4], [3,1,2,4]. 
		//Minimums are 3, 1, 2, 4, 1, 1, 2, 1, 1, 1.
		//Sum is 17.
		
		int[] arr = {3,1,2,4};
		
		// brute force
		bruteForceMethod(arr);

	}

}
