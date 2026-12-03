class Solution {
    public int search(int[] nums, int target) {
        int l=0;
        int r=nums.length-1;
        int start=findMin(nums);
        while(l<=r){
            int m=(l+r)/2;
            int M=indexMap(m, start, nums.length);
            if(nums[M]==target) return M;
            else if(nums[M]<target) l=m+1;
            else r=m-1;
        }
        return -1;
    }
    public int indexMap(int i, int start, int size){
        return (i+start)%size;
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
