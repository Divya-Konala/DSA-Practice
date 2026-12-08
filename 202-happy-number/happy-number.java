class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while(n > 0){
            int sumOfSquares = 0;
            int temp = n;
            while(temp>0){
                int ones = temp % 10;
                temp = temp /10;
                sumOfSquares += ones * ones;
            }
            n = sumOfSquares;
            if(!set.add(n)) break;
        }
        return (n==1)?true:false;
    }
}