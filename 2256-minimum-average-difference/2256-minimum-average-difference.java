
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long sumFirst = 0;
        long sumLast = 0;
        for (int i = 0; i < n; i++) {
            sumLast += nums[i];
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            sumFirst += nums[i];
            sumLast -= nums[i];

            long leftAverage = sumFirst / (i + 1);

            long rightAverage = 0;

            if (i != n - 1) {
                rightAverage = sumLast / (n - i - 1);
            }

            long average = Math.abs(leftAverage - rightAverage);

            if (average < min) {
                min = average;
                ans = i;
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna