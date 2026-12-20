class Solution {
    public long maximumStrength(int[] nums, int k) {
        final long NEG = Long.MIN_VALUE / 4; // "impossible" marker, safe from overflow

        // best[j]   = max strength using j subarrays, all finished so far
        // ending[j] = same, but the j-th subarray ends exactly at the current element
        long[] best = new long[k + 1];
        long[] ending = new long[k + 1];
        java.util.Arrays.fill(best, NEG);
        java.util.Arrays.fill(ending, NEG);
        best[0] = 0;

        for (int x : nums) {
            // go from k down to 1 so best[j-1] still excludes the current element
            for (int j = k; j >= 1; j--) {
                long weight = (long) (k - j + 1) * ((j % 2 == 1) ? 1 : -1);

                // extend the j-th subarray, or start it fresh here
                ending[j] = Math.max(ending[j], best[j - 1]) + weight * x;

                best[j] = Math.max(best[j], ending[j]);
            }
        }
        return best[k];
    }
}