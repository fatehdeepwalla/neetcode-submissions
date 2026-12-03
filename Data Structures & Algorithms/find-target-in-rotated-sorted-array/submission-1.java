class Solution {
    public int search(int[] nums, int target) {
        int l=findMin(nums);
        int r=nums.length-1;

        int start=l;

        while(l<=r){
            int m=(l+r)/2;
            if(nums[m]==target) return m;
            else if(nums[m]<target) l=m+1;
            else r=m-1;
        }

        l=0;
        r=findMin(nums)-1;
        while(l<=r){
            int m=(l+r)/2;
            if(nums[m]==target) return m;
            else if(nums[m]<target) l=m+1;
            else r=m-1;
        }
        return -1;
    }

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

        return start;
    }
}
