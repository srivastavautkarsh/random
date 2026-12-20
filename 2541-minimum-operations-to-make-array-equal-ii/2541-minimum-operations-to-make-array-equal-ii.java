class Solution {
    public long minOperations(int[] nums1, int[] nums2, int k) {
        if (k == 0) {
            return java.util.Arrays.equals(nums1, nums2)?0:-1;
        }

        long incr = 0; 
        long decr = 0; 

        for (int i = 0; i < nums1.length; i++) {
            int diff = nums2[i] - nums1[i];

            if (diff % k != 0) return -1;
            if (diff > 0) incr += diff / k;
            else          decr += -diff / k;
        }

        // every operation does one +k and one -k, so they must balance
        return incr == decr ? incr : -1;
    }
}