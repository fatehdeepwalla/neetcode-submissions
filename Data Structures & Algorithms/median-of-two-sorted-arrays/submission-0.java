class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] combined=new int[nums1.length+nums2.length];
        int i=0;
        int j=0;
        int k=0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]<=nums2[j]){
                combined[k]=nums1[i];
                i++;
                k++;
            }
            else{
                combined[k]=nums2[j];
                j++;
                k++;
            }
        }

        while(i<nums1.length){
            combined[k]=nums1[i];
            i++;
            k++;
        }

        while(j<nums2.length){
            combined[k]=nums2[j];
            j++;
            k++;
        }
        int index=combined.length/2;
        if(combined.length%2==0){
            return (double)(combined[index]+combined[index-1])/2;
        }
        return combined[index];
    }
}
