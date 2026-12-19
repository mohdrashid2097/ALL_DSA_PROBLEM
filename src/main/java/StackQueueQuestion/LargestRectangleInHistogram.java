package StackQueueQuestion;

import java.util.Stack;

public class LargestRectangleInHistogram {
	
	public static int[] getNSL(int[] heights) {
		int n = heights.length;
		int[] result = new int[n];
		Stack<Integer> st = new Stack();
		for(int i=0;i<n;i++) {
			while(!st.isEmpty() && heights[st.peek()] >= heights[i]) {
				st.pop();
			}
			
			result[i] = st.isEmpty()?-1:st.peek();
			st.push(i);
		}
		return result;
	}
	
	public static int[] getNSR(int[] heights) {
		int n = heights.length;
		int[] result = new int[n];
		Stack<Integer> st = new Stack();
		for(int i=n-1;i>=0;i--) {
			while(!st.isEmpty() && heights[st.peek()] >= heights[i]) {
				st.pop();
			}
			
			result[i] = st.isEmpty()?n:st.peek();
			st.push(i);
		}
		return result;
		
	}

	public static int largestRectangleArea(int[] heights) {
        int result = 0;
        int n = heights.length;
        int[] NSL = getNSL(heights); // Next smaller element to left
        int[] NSR = getNSR(heights); // Next smaller element to right
        
        for(int i=0;i<n;i++) {
        	int prevMinIndex = NSL[i];
        	int nextMInIndex = NSR[i];
        	
        	int area = (nextMInIndex - prevMinIndex -1) * heights[i];
        	result = Math.max(result, area);
        }
        
        
        return result;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] heights = {2,1,5,6,2,3};
		System.out.println("Largest Rectangle Area"+largestRectangleArea(heights));
		

	}

}
