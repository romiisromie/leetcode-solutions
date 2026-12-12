class Solution {
    public long maxProduct(int[] nums) {
        long mx1 = 0;
        long mx2 = 0;
        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val >= mx1) {
                mx2 = mx1;
                mx1 = val;
            } else if (val > mx2) {
                mx2 = val;
            }
        }
        return 100_000L * mx1 * mx2;
    }
}