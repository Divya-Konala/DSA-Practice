class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int highest = 0;
        for(int num:nums){
            int count = map.getOrDefault(num, 0);
            highest = Math.max(highest, count+1);
            map.put(num, count+1);
        }
        for(int key: map.keySet()){
            if(map.get(key) == highest) return key;
        }
        return nums[0];
    }
}