class Solution {
    public int minimumRecolors(String blocks, int k) {
        int presentCount=0;
        for(int i=0;i<k;i++){
            char ch = blocks.charAt(i);
            if(ch=='B') presentCount++;
        }
        int maxCount=presentCount;
        for(int i=k;i<blocks.length();i++){
            char ch = blocks.charAt(i);
            if(ch=='B') presentCount++;
            if(blocks.charAt(i-k)=='B') presentCount--;
            maxCount=Math.max(maxCount,presentCount);
        }
        return (maxCount>=k)?0:k-maxCount;
    }
}