import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        Arrays.sort(nums);

        long maxAbs1 = 0;
        long maxAbs2 = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= maxAbs1) {
                maxAbs2 = maxAbs1;
                maxAbs1 = val;
            } else if (val > maxAbs2) {
                maxAbs2 = val;
            }
        }

        long ans = 100000L * maxAbs1 * maxAbs2;

        if (n >= 4) {
            long case1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];

            long case2 = (long) nums[0] * nums[1] * nums[n - 1];

            ans = Math.max(ans, Math.max(case1, case2));
        }

        return ans;
    }
}