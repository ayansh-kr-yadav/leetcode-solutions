// 23 ms | 165.8 MB

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate left DP
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate right DP
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Change first or last element
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Try changing every middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend from either side
            int curr = Math.max(left[i - 1], right[i + 1]) + 1;

            int diff = nums[i + 1] - nums[i - 1];

            // Try connecting both sides
            if (diff % 2 == 0) {
                int d = diff / 2;

                int l = 1;
                int r = 1;

                // Check left side
                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                // Check right side
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                curr = Math.max(curr, l + r + 1);
            }

            ans = Math.max(ans, curr);
        }

        return ans;
    }
}
