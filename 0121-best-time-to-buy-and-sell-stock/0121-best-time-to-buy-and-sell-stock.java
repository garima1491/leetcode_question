class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice = prices[0];
        int maxProfit = 0;
        for(int index = 1; index<prices.length;index++){
            if(prices[index]<buyPrice){
                buyPrice = prices[index];
            }else if(prices[index]-buyPrice>maxProfit){
                maxProfit = prices[index]- buyPrice;
            }
        }
        return maxProfit;
    }
}