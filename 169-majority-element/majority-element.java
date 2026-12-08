class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int highest = 0;
        int majority = nums[0];
        for(int num:nums){
            int count = map.getOrDefault(num, 0) + 1;
            map.put(num, count);
            if(count > highest){
                highest = count;
                majority = num;
            }
        }
        return majority;
    }
}