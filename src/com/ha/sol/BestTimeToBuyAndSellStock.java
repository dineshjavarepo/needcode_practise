package com.ha.sol;

public class BestTimeToBuyAndSellStock {
	
	 public int maxProfit(int[] prices) {
		 
		 int buy = 0;
		 int profit =0;
		 
		 for(int sell=1;sell<prices.length;sell++) {
			 
			 if(prices[buy] < prices[sell]) {
				 
				 profit += prices[sell]-prices[buy];
				 
			 }
				 
			  buy++;
				 
		 }
		 
		 return profit;
	        
	 }

}
