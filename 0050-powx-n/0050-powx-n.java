class Solution {
    public double myPow(double x, int n) {
        // Base cases to skip billions of unnecessary iterations
        if (x == 1.0 || n == 0) return 1.0;
        if (x == -1.0) return (n % 2 == 0) ? 1.0 : -1.0;

        long exp = Math.abs((long) n);
        double result = 1.0;

        for (long i = 0; i < exp; i++) {
            result *= x;
        }

        return n < 0 ? 1.0 / result : result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna