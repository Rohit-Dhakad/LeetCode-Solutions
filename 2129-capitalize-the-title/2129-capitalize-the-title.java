class Solution {
    public String capitalizeTitle(String title) {

         String[] words = title.split(" ");
          String result = "";
          String newWord = " " ;

         for(String str : words){
            
             if(str.length() == 1 || str.length() == 2){
                 newWord =  str.toLowerCase() ;
         }else{
                newWord =  str.substring(0,1).toUpperCase() + str.substring(1).toLowerCase() ;
         }
           result += newWord + " " ;

         }
         return (result.trim()) ;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna