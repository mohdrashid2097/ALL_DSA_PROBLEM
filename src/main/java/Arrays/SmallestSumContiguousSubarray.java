package Arrays;

public class SmallestSumContiguousSubarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr =  {3, -4, 2, -3, -1, 7, -5};
		
		// minimum contiguous sub array sum
		int ans = Integer.MAX_VALUE;
		int currMin = Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(currMin > 0) {
				currMin = arr[i];
			}
			else {
				currMin += arr[i];
			}
			ans = Math.min(ans, currMin);
		}
		
		System.out.println("Smallest Sum Contiguous Subarray: "+ans);

	}

}
