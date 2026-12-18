package Arrays;

public class MinimumSizeSubarraySum {
	
	public static int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int j=0;
        int minLength = Integer.MAX_VALUE;
        int currSum = 0;
        int n=nums.length;
        while(j<n && i<n){
            currSum += nums[j];
            while(currSum >= target) {
            	minLength = Math.min(minLength, j-i+1);
            	currSum -= nums[i];
            	i++;
            }
            j++;
        }

        return minLength;

    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int target = 7; 
		int[] nums = {2,3,1,2,4,3};
		System.out.println("minSubArrayLen: "+minSubArrayLen(target, nums));

	}

}
