class Solution {
    public int maxProfit(int[] prices) {
        int currMax = 0;
        int minBuy = prices[0];

        for(int i = 1; i < prices.length; i++){
            if(minBuy > prices[i]){
                minBuy = prices[i];
            } else {
                currMax = Math.max(currMax, prices[i] - minBuy);
            }
        }

        return currMax;
    }
}
