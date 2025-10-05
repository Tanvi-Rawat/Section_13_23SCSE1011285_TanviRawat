//121. Best Time to Buy and Sell Stock
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/
class Solution {
    public int maxProfit(int[] prices)  {
    int profit = 0;
    int n =prices.length;
    int low = prices[0];
    for (int i=0;i<n;i++)
    {
        int temp=prices[i]-low;
        profit = Math.max(profit,temp);
        if(prices[i]<low)
        {
            low = prices[i];
        }
    }   
    return(profit);

    }
}