class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
       
        int[] prefixCount = new int[n + 1];
        prefixCount[0] = 1; 

        int currentOdds = 0;
        int result = 0;

        for (int num : nums) {
            currentOdds += num % 2;

          
            if (currentOdds >= k) {
                result += prefixCount[currentOdds - k];
            }

            prefixCount[currentOdds]++;
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna