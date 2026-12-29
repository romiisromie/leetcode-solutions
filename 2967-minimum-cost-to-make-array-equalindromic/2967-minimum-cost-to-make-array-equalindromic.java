import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int median = nums[n / 2];

        int lowerPal = median;
        while (!isPalindrome(lowerPal)) {
            lowerPal--;
        }

        int upperPal = median;
        while (!isPalindrome(upperPal)) {
            upperPal++;
        }

        long cost1 = calculateCost(nums, lowerPal);
        long cost2 = calculateCost(nums, upperPal);

        return Math.min(cost1, cost2);
    }

    private boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int original = x;
        int reversed = 0;
        while (x > 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return original == reversed;
    }

    private long calculateCost(int[] nums, int target) {
        long cost = 0;
        for (int num : nums) {
            cost += Math.abs((long) num - target);
        }
        return cost;
    }
}