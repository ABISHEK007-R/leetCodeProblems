class Solution {
    public int[] getSneakyNumbers(int[] nums) {
    int ans[]=new int[2];
    ArrayList<Integer> list=new ArrayList<>();
    int j=0;
    for(int i=0;i<nums.length;i++){
        if(list.contains(nums[i])){
        ans[j]=nums[i];
        j++;
        }  
    else{
       list.add(nums[i]);
    }
    }
    return ans;
    }
}