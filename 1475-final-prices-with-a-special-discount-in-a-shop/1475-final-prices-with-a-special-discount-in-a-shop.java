class Solution {
    public int[] finalPrices(int[] prices) {
        int[] x=new int[prices.length];
        for(int i=0; i<prices.length; i++){
             x[i]=prices[i];
            for(int j=i+1; j<prices.length; j++){
                if(prices[i]>=prices[j]){
                    x[i]=prices[i]-prices[j];
                    break;
                }
                else{
                    // x[i]=prices[i];
                }
            }
            // x[i]=prices[i];
        }
        return x;
    }
}