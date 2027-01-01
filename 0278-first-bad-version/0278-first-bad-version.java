/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        if(n==1) return 1;
        return binSearch(1,n);
    }
    private int binSearch(int l,int r){
        if(l==r) return l;
        if(l+1==r) return (isBadVersion(l)?l:r);
        int mid= l+(r-l)/2;
        return isBadVersion(mid)?binSearch(l, mid):binSearch(mid+1,r);
    }
}   