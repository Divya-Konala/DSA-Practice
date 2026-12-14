class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i1=0,i2=0;
        int[] finalNums = new int[m+n];
        for(int i=0;i<(m+n);i++){
            if(i1<m && (i2 >= n || nums1[i1]<=nums2[i2])){
                finalNums[i] = nums1[i1];
                i1++;
            }else{
                finalNums[i] = nums2[i2];
                i2++;
            }
        }
        for (int i = 0; i < m + n; i++) {
            nums1[i] = finalNums[i];
        }
    }
}