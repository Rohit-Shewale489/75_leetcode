
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate total sum
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        // Step 2: Initialize variables
        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int answer = 0;

        // Step 3: Traverse the array
        for (int i = 0; i < n; i++) {

            // Calculate left sum
            prefixSum += nums[i];

            // Calculate left average
            long leftAvg = prefixSum / (i + 1);

            // Calculate right sum
            long rightSum = totalSum - prefixSum;

            // Calculate right average
            long rightAvg = 0;

            if (i < n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Calculate absolute difference
            long difference = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}
