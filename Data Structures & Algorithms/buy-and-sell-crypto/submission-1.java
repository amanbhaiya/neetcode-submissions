class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buy = 0;
        for(int i = 1; i < prices.length; i++){
            if(prices[buy] < prices[i]){
                maxProfit = Math.max(maxProfit, prices[i] - prices[buy]);
            } else {
                buy = i;
            }
        }
        
        return maxProfit;
    }
}
