class Solution {
    public int longestOnes(int[] nums, int k) {
        int ans = 0 ;
        int window = 0 ;
        int left = 0 ;
        for(int right = 0 ; right < nums.length ; right++){
            window = window + nums[right] ;
            while(window + k < right - left + 1){
                window = window - nums[left] ;
                left++;
            }
            ans = Math.max(ans , right - left + 1) ;
        }
        return ans ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna