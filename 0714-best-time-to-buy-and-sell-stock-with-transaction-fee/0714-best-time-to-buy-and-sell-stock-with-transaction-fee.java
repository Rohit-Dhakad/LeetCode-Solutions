class Solution {
    public int maxProfit(int[] prices, int fee) {
        // int profit = 0 ;
        // int buyPrice = prices[0] ;
        // for(int i = 1 ; i < prices.length ; i++){
        //     int currentPrice = prices[i] - buyPrice - fee ;
        //       profit = Math.max(profit , currentPrice ) ;
        //      buyPrice = Math.min(buyPrice , prices[i] - profit) ;
        // }
        // return profit ;(
        int buy = Integer.MIN_VALUE ;
        int sell = 0 ;

        for(int i = 0 ; i < prices.length ; i++){
            buy = Math.max(buy , sell-prices[i]) ;
            sell = Math.max(sell , buy + prices[i] - fee);
        }
        return sell ;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna