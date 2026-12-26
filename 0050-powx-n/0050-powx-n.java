class Solution {
    public double myPow(double x, int n) {
        
        long exp = Math.abs((long) n);
        double result = 1.0;
        double currentProduct = x;
        
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result *= currentProduct;
            }
            currentProduct *= currentProduct;
            exp >>= 1;
        }
        

        return n < 0 ? 1.0 / result : result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna