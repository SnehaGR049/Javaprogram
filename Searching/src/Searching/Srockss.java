package Searching;

public class Srockss {
	public static int buyAndSellStocks(int[] prices) {
		int buyprices= Integer.MIN_VALUE;
		int maxProfit=0;
		
		for(int i=0; i<prices.length; i++){
			if(buyprices < prices[i])
			{
				int profit= prices[i]-buyprices;
				maxProfit=Math.max(maxProfit, buyprices);
			}
			else
			{
				buyprices=prices[i];
			}
		}
		return maxProfit;
	}
	public static void main(String[] args) {
		int[] prices= {7,1,5,3,6,4};
		int max= buyAndSellStocks(prices);
		System.out.println("the max profit obtaind is:"+max);
	}
}
