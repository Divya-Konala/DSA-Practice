class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int num : nums) {
            long val = num;
            if (val >= max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }

            if (val <= min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }
        }

        long pair1 = Math.abs(max1 * max2);
        long pair2 = Math.abs(min1 * min2);
        long pair3 = Math.abs(min1 * max1);

        return Math.max(pair1, Math.max(pair2, pair3)) * 100000L;
    }
}