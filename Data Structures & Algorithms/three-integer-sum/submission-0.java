class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                for(int k=j+1;k<nums.length;k++){
                    if(nums[i]+nums[j]+nums[k]==0){
                        List<Integer> temp=new ArrayList<>(List.of(nums[i],nums[j],nums[k]));
                        temp.sort(null);
                        if(!ans.contains(temp)) ans.add(temp);
                    }
                }
            }
        }
        return ans;
    }
}
