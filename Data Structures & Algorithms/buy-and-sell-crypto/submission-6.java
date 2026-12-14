class Solution {
    public int maxProfit(int[] prices) {
        int maxP=Integer.MIN_VALUE;
        int left=0;
        for(int right=0;right<prices.length;right++){
            int profit = prices[right]-prices[left];
            maxP=Math.max(maxP,profit);
            if(prices[left]>prices[right]){
                left=right;
            }
        }
        return maxP;
    }
}
