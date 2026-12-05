class Solution {
    public int maxArea(int[] heights) {
        
        int maxW=Integer.MIN_VALUE;

        for(int L=0;L<heights.length;L++){
            if(L!=0 && heights[L]<=heights[L-1]) continue;
            for(int R=heights.length-1;R>L;R--){
                if(R!= heights.length-1 && heights[R]<=heights[R+1]) continue;
                int currW=Math.min(heights[L],heights[R])*(R-L);
                maxW=Math.max(currW,maxW);
            }
        }
        return maxW;
    }
}
