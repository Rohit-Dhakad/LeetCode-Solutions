class Solution {
    public int minDeletion(String s, int k) {
        int count = 0 ;
        int ans = 0 ;
        int freq[] = new int[26] ;
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i) ;
            freq[ch-'a']++;
        }

        for(int c : freq){
            if(c > 0){
                count++;       
             }     
        }

        if(count <= k){
            return 0 ;
        }
       Arrays.sort(freq);
        for(int i = 0 ; i < 26 ; i++){
            if(freq[i] > 0 && count > k){
                ans += freq[i];
                count-- ;
            }
        }
        return ans ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna