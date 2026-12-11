/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    private int pick;
    public int guessNumber(int n) {
        int i=1,j=n;
        while(i<=j){
            int mid=i+(j-i)/2;
            int ans = guess(mid);
            switch(ans){
                case 0: return mid;
                case 1: i=mid+1;
                        break;
                case -1: j=mid-1;
                        break;
            }
        }
        return -1;
    }
}