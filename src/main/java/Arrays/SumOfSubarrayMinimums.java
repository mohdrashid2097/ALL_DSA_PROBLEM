package Arrays;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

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
	
	//Next smallest element to left
	public static int[] getNSL(int[] arr) {
		int n = arr.length;
		int[] result = new int[n];
		Stack<Integer> st = new Stack();
		for(int i=0;i<arr.length;i++) {
			
			while(!st.isEmpty() && arr[st.peek()] > arr[i]) {
				st.pop();
			}
			
			result[i] = st.isEmpty()?-1:st.peek();
			st.push(i);
		}
		
		return result;
		
	}
	
	//Next smallest element to Right
	
	public static int[] getNSR(int[] arr) {
		int n = arr.length;
		int[] result = new int[n];
		Stack<Integer> st = new Stack<Integer>();
		for(int i=n-1;i>=0;i--) {
			while(!st.isEmpty() && arr[st.peek()] >= arr[i]) { // non strictly less
				st.pop();
			}
			result[i] = st.isEmpty()?n:st.peek();
			st.push(i);
		}
		
		return result;
	}
	
	//optimum solution
	public static void minimumSubarraySum(int[] arr) {
		
		int[] NSL = getNSL(arr); //Next smaller to left
		int[] NSR = getNSR(arr); //Next smaller to right
		
		 long sum = 0;
		 int mod = 10000007;
		 int n = arr.length;
		 for(int i=0;i<n;i++) {
			 long leftSIndex = NSL[i];
			 long rightSIndex = NSR[i];
			 
			 long totalWays = (i-leftSIndex) * (rightSIndex - i);
			 long sumOfTotalWays = arr[i]*totalWays;
			 sum = (sum + sumOfTotalWays)%mod;
		 }
		 
		 System.out.println("MinimumSubarraySum: "+sum);
		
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
		//bruteForceMethod(arr);
		
		// optimum solution
		minimumSubarraySum(arr);

	}

}
