class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length <= 1) return 0;
        int maxProfit = 0;
        // greatest profit is the biggest difference between sell and buy
        int buy = 0;
        int sell = 1;
        while (buy < sell && sell < prices.length) {
            int profit = prices[sell] - prices[buy];
            if (profit > maxProfit) {
                System.out.println("buy idx: " + buy + " sell idx: " + sell);
                maxProfit = profit;
            }
            if (prices[sell] > prices[buy]) {
                sell++;
            } else {
                buy = sell;
                sell++;
            }
        }
        
        return maxProfit;
    }
}
