/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i=1,j=n;
        while(i<=j){
            int mid=i+(j-i)/2;
            boolean isBad = isBadVersion(mid);
            if(!isBad) i=mid+1;
            else if(isBad && mid==1) return mid;
            else{
                boolean isPrevVersionBad = isBadVersion(mid-1);
                if(!isPrevVersionBad) return mid;
                j=mid-1;
            }
        }
        return 1;
    }
}