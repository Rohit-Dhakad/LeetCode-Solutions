class Solution {
    public int firstUniqChar(String s) {

        // for(int i = 0 ; i < s.length() ; i++){
        //     char ch = s.charAt(i) ;
        //     for(int j  = i+1 ; j < s.length() ; j++){
        //             char chh = s.charAt(j) ;
        //             if(ch == chh ){
        //                 break ;
        //             }else{
        //                 return i ;
        //             }

        //     }
        // }

        // return -1 ;

        int freq[] = new int[26] ;
        int i = 0 ;
        for( ; i < s.length() ; i++){
            char ch = s.charAt(i) ;
            freq[ch -'a']++;
        }

        for(int j = 0 ; j < s.length() ; j++){
            char ch = s.charAt(j);
              if(freq[ch-'a'] ==1 ){
                return j ;
              }
        }
        
        return -1 ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna