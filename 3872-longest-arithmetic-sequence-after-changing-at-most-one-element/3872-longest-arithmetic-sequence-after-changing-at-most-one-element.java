class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];
            if (i >= 2 && nums[i - 1] - nums[i - 2] == diff) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];
            if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        ans = Math.max(ans, 1 + right[1]);
        ans = Math.max(ans, 1 + left[n - 2]);

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            int span = nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                int d = span / 2;
                int leftLen = (i - 1 == 0 || nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int rightLen = (i + 1 == n - 1 || nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}