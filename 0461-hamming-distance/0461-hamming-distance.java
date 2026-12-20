class Solution {
    public int hammingDistance(int x, int y) {
        return countBits(x^y);
    }
    private int countBits(int n){
        return n==0?0:((n&1)+countBits(n/2));
    }
}