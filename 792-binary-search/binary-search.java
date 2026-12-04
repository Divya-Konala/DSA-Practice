class Solution {
    public int search(int[] nums, int target) {
        if(nums.length == 1){
            return (nums[0] == target) ? 0 : -1;
        }
        int i=0,j=nums.length -1;
        while(i<=j){
            if(i == j){
                return (nums[i] == target) ? i : -1;
            }
            int mid = (i + j)/2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] > target) j = mid - 1;
            else i = mid + 1;
        }
        return -1;
    }
}