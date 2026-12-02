class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int maxSum=0;
        for(int i=0; i<k; i++)
            maxSum += nums[i];
        int windowSum = maxSum;
        for(int i=k; i<nums.length; i++){
            windowSum = windowSum - nums[i-k] + nums[i];
            maxSum = Math.max(windowSum, maxSum);
        }
        return (double)maxSum/k;
    }
}