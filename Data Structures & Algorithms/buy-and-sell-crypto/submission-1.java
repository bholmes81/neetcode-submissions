class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length <= 1) return 0;
        int maxProfit = 0;
        int buy = 0;
        int sell = 1;
        while (buy < sell && sell < prices.length) {
            int profit = prices[sell] - prices[buy];
            if (profit > maxProfit) {
                maxProfit = profit;
            }
            
            if (prices[buy] > prices[sell]) {
                buy = sell;
            }
            sell++;
        }
        
        return maxProfit;
    }
}
