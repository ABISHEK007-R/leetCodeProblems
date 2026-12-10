class Solution {
    public int alternatingSum(int[] nums) {
    int sum=0;
    boolean witch=true;
    for(int i=0;i<nums.length;i++){
        if(witch){
            sum+=nums[i];
            witch=false;
        }
        else{
            sum-=nums[i];
            witch=true;
        }
    } 
    return sum;  
    }
}