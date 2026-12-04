public class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int n = height.length;
        int res = 0;
        int [] leftMax= new int[n];
        int [] rightMax= new int[n];
        Arrays.fill(leftMax, Integer.MIN_VALUE);
        Arrays.fill(rightMax, Integer.MIN_VALUE);

        for (int i = 0; i < n; i++) {
            if(i==0) {
                leftMax[i]=height[i];
                continue;    
            }
            leftMax[i]=Math.max(leftMax[i-1],height[i]);
        }

        for (int i = n-1; i >= 0; i--) {
            if(i==n-1) {
                rightMax[i]=height[i];
                continue;    
            }
            rightMax[i]=Math.max(rightMax[i+1],height[i]);
        }

        for (int i = 0; i < n; i++) {
            int left = leftMax[i];
            int right = rightMax[i];
            res += Math.min(left, right) - height[i];
        }
        return res;
    }
}