class Solution {

    public int maxVowels(String s, int k) {
        int n = s.length() ;
        int vowelCount = 0 ;
        for( int i = 0 ; i < k ; i++){
            if(vowelCount(s.charAt(i))){
                vowelCount++;
            }
        }
        int maxVowelCount = vowelCount ;

        for(int i = k ; i < n ; i++){
             if(vowelCount(s.charAt(i))){
                vowelCount++;
             }

              if(vowelCount(s.charAt(i-k))){
               vowelCount-- ;
              }

                 maxVowelCount = Math.max(maxVowelCount , vowelCount) ; 
        }
    

      
      return maxVowelCount ;


    }

    public boolean vowelCount(char c){
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna