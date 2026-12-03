class Solution {
    public int maxProfit(int[] prices) {
        int max_pro = 0;
        int buy_day = Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            int curr_profit = 0;
            if(prices[i]<buy_day)buy_day = prices[i];
            curr_profit = prices[i]-buy_day;
            max_pro = Math.max(max_pro,curr_profit);
        }
        return max_pro;
    }
}