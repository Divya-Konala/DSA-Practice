import java.util.Arrays;
class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        long highestProd1 = (long)nums[n-1]*nums[n-2]*100000;
        long highestProd2 = (long)nums[0]*nums[1]*100000;
        long highestProd3 = (long)nums[0]*nums[n-1]*100000*-1;
        long highest = Math.max(highestProd1,highestProd2);
        highest = Math.max(highestProd3,highest);
        return highest;

    }
}