class Solution {
    public int maxArea(int[] heights) {
        int L=0;
        int R=heights.length-1;
        int maxW=Integer.MIN_VALUE;

        while(L<R){
                int currW=Math.min(heights[L],heights[R])*(R-L);
                maxW=Math.max(currW,maxW);

                int leftTemp=Math.min(heights[L+1],heights[R])*(R-L-1);
                int rightTemp=Math.min(heights[L],heights[R-1])*(R-L-1);
                if(leftTemp>rightTemp) L++;
                else R--;

        }
        return maxW;
    }
}
