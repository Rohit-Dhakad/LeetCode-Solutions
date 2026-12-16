class Solution {
    public int numberOfSubstrings(String s) {
        
          int[] last ={-1, -1 , -1 } ;
          int count  = 0 ;
          for(int i = 0 ; i < s.length() ; i++){
            last[s.charAt(i) - 'a'] = i ;
            if(last[0] != -1 && last[1] != -1 && last[2] != -1){
                int minIdx = Math.min(last[0] , Math.min(last[1] , last[2])) ;
                count += (minIdx + 1) ;
            }
          }
          return count ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna