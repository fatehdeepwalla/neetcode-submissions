class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int total=0;
        int max=0;
        for(int i=0;i<piles.length;i++){
            total=total+piles[i];
            max=Math.max(max,piles[i]);
        }
        int k=max;

        while(hours(k, piles)<=h){
            k--;
        }
        return k+1;
    }

    public int hours(int rate, int [] piles){
        int result=0;
        for(int i=0;i<piles.length;i++){
            result+=piles[i]/rate + (piles[i]%rate==0?0:1);
        }
        return result;
    }
}
