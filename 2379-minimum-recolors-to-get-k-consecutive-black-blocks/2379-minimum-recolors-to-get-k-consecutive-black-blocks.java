class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n = blocks.length();
        int whitecount = 0;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                whitecount++;
            }
        }
        int minRecolors = whitecount;
        for (int i = k; i < n; i++) {
            //expands window 
            if (blocks.charAt(i) == 'W') {
                whitecount++;
            }
            //shrinks window 
            if(blocks.charAt(i-k)=='W'){
                whitecount--;
            }
              minRecolors = Math.min(whitecount,minRecolors);
        }
       
       return minRecolors;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna