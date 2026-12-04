class Solution {
    public int findMin(int[] nums) {
        int l=0;
        int r=nums.length-1;
        int start=0;

        while(l<=r){
            int m=(l+r)/2;
            if(nums[l]<=nums[r]) {
                start=l;
                break;
            }
            else if(nums[l]<=nums[m]){
                l=m+1;
                //start=m+1;
            }
            else {
                r=m;
                //start=m;
            }
        }

        return nums[start];
    }
}
