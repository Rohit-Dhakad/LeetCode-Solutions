class Solution {
    public int findMaxLength(int[] nums) {
      HashMap<Integer,Integer> map = new HashMap<>();
      int sum = 0;
      int maxLength = 0 ;
      map.put(sum , -1) ;
      for(int i = 0 ; i < nums.length ; i++){
        if(nums[i] == 0){
            sum -= 1 ;
        }else{
            sum += 1 ;
        }
       
        if(map.containsKey(sum)){
            maxLength = Math.max(maxLength , i - map.get(sum)) ;
        }else{
            map.put(sum , i) ;
        }
      }
      return maxLength ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna