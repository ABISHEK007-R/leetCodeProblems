class Solution {
     ArrayList<List<Integer>> ans =new ArrayList<>();
    public void permutation(int nums[],int fi){
        if(fi==nums.length-1){
            List<Integer> cur=new ArrayList<>();
            for(int a:nums){
             cur.add(a);
            }
            if(ans.contains(cur)){
                return;
            }
            ans.add(cur);
            return;
        }
        for(int i=fi;i<nums.length;i++){
            swap(nums,i,fi);
            permutation(nums,fi+1);
            swap(nums,i,fi);
        }
    }
    public void swap(int[] nums,int i,int fi){
        int temp=nums[i];
        nums[i]=nums[fi];
        nums[fi]=temp;
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
     permutation(nums,0);
     return ans;     
    }
}