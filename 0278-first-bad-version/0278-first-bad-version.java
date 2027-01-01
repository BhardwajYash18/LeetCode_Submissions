/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 0, high = n;
        int mid = 0;
        while (low <= high) {
            mid = low + (high - low)/2;
            if (isBadVersion(mid) == true){
                if (isBadVersion(mid - 1) == false){
                    return mid;
                }
                else {
                    high = mid - 1;
                }
            }
            else {
                low = mid + 1;
            }
        }
        return mid;
    }
}