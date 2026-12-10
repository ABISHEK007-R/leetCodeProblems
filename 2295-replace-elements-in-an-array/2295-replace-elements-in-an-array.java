class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> a=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            a.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++)
        {
           int hoo=a.get(operations[i][0]);
           nums[hoo]=operations[i][1];
           a.put(nums[hoo],a.get(operations[i][0]));
           
        }
        return nums;
    }
}