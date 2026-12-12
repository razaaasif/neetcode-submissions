class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int currentPrice = prices[0];
        for(int i = 1; i < prices.length; i++){
            if(prices[i] > currentPrice){
                maxProfit = Math.max(maxProfit, prices[i] - currentPrice);
            } else {
                //carry forward current price for max profit
                currentPrice = prices[i];
            }
        }
        return maxProfit;
    }
}
