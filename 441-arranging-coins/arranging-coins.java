class Solution {
    public int arrangeCoins(int n) {
        long i=1,j=n;
        while(i<=j){
            long mid = i + (j-i)/2;
            long coinsRequired = coinsRequiredHelper(mid);
            if(coinsRequired>n) j=mid-1;
            else i=mid+1;
        }
        return (int)j;
    }
    public long coinsRequiredHelper(long k){
        return k * (k+1)/2;
    }
}