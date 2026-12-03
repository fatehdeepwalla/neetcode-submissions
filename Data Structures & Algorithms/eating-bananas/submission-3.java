class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int total=0;
        int max=0;
        for(int i=0;i<piles.length;i++){
            total=total+piles[i];
            max=Math.max(max,piles[i]);
        }

        int l=1;
        int r=max;
        int k=0;
        int result=0;
       
        while(l<=r){
            k=(l+r)/2;
            if(hours(k, piles)<=h) {
                result=k;
                r=k-1;
            } 
            else {
                l=k+1;
            } 
        }
        return result;
    }

    public int hours(int rate, int [] piles){
        int result=0;
        for(int i=0;i<piles.length;i++){
            result+=Math.ceil((double)piles[i]/rate);
        }
        return result;
    }
}
