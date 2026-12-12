
import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        Arrays.sort(nums);

        // Find two largest absolute values
        long first = 0;
        long second = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }

        // Replace one element with +100000 or -100000
        long ans = 100000L * first * second;

        // Check original maximum product (n >= 4)
        if (n >= 4) {
            long a = (long) nums[n - 1]
                   * nums[n - 2] * nums[n - 3];

            long b = (long) nums[0]
                   * nums[1] * nums[n - 1];

            ans = Math.max(ans, Math.max(a, b));
        }

        return ans;
    }
}
