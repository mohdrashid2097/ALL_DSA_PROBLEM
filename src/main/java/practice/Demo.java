package practice;

import java.util.ArrayDeque;
import java.util.Deque;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		
		int[] arr = {4, 3, -1, 7, 0, 3, -3, 2};
		Deque<Integer> min = new ArrayDeque();
		Deque<Integer> max = new ArrayDeque();
		int k=4;
		
		for(int i=0;i<arr.length;i++) {
			
			while(!min.isEmpty() && arr[min.peekLast()] >= arr[i]) {
				min.pollLast();
			}
			
			while(!max.isEmpty() && arr[max.peekLast()] <= arr[i]) {
				max.pollLast();
			}
			
			min.offerLast(i);
			max.offerLast(i);
			if(i>=k-1) {
				int minElm = arr[min.peekFirst()];
				int maxElm = arr[max.peekFirst()];
				
				System.out.println("Minimum: "+minElm);
				System.out.println("Maximum: "+maxElm);
			}
		}
		
		
		
		
	}

}
