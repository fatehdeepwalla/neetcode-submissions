class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int profit=0;
        int L=0;
        for(int R=1;R<n;R++){
            int temp=prices[R]-prices[L];
            profit=Math.max(profit,temp);
            if(prices[R]<prices[L]) L=R;  
        }
        return profit;
    }
}
