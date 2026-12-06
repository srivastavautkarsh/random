class Solution {
    private int k;
    private int recurse(int n, int f) {
        if (f * f > n) return -1;
        if (n % f == 0 && --k == 0) return f;// going down: small factors in ascending order
        int res = recurse(n, f + 1);
        if (res != -1) return res;// coming back up: f is descending, so n/f is ascending
        if (n % f == 0 && f != n / f && --k == 0) return n / f;
        return -1;
    }

    public int kthFactor(int n, int k) {
        this.k = k;
        return recurse(n, 1);
    }
}