class Solution {
    public int maxProfit(int[] prices) {
        int left = prices[0]; 
        int right = prices[0];
        int currentMaxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > right && (prices[i]-left > currentMaxProfit)) right = prices[i];
            if (prices[i] < left && (right-prices[i] > currentMaxProfit)) {
                left = prices[i];
                if (i+1<prices.length) right = prices[i+1];
                else return currentMaxProfit;
            }
            currentMaxProfit = Math.max(right - left, currentMaxProfit);
        }
        return currentMaxProfit;
    }
}
