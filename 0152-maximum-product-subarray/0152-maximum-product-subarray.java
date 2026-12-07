class Solution {
    public int maxProduct(int[] nums) {
        int maxProduct = nums[0] ;
        int minProduct = nums[0];
        int answer = nums[0] ;
        for(int i = 1 ;i < nums.length ; i++){
           if(nums[i] < 0){
            int temp  = maxProduct ;
            maxProduct = minProduct ;
            minProduct = temp ;
           }

           maxProduct = Math.max(nums[i] , nums[i] *  maxProduct);
           minProduct = Math.min(nums[i] , nums[i]* minProduct ) ;
           answer = Math.max(answer , maxProduct ) ;
        }

        return answer;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna