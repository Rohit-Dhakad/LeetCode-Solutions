class Solution {
    public int maxSubarraySumCircular(int[] nums) {
         int currentSumMax = nums[0];
          int maxSum = nums[0] ;

         int currentSumMin = nums[0];
        int minSum = nums[0] ; 

       int totalSum = 0;

        for(int i = 0 ; i < nums.length ; i++){
            totalSum += nums[i] ;
            // kadens 
           if(i>0){
             currentSumMax = Math.max(nums[i] ,nums[i] + currentSumMax);
            maxSum = Math.max(maxSum , currentSumMax) ;

             // reverse kadens 
            currentSumMin = Math.min(nums[i] ,nums[i] + currentSumMin);
            minSum = Math.min(minSum , currentSumMin) ;
           }
        }

        if(maxSum < 0 ){
            return maxSum ;
        }
          return Math.max(maxSum , totalSum-minSum)   ; 
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna