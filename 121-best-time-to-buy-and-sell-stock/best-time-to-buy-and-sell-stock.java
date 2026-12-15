class Solution {
    public int maxProfit(int[] prices) {
        int mini=prices[0] ,profit=0;
        for(int price:prices){
            mini=Math.min(price,mini);
            profit=Math.max(profit,price-mini);
        }
return profit;
    }
}