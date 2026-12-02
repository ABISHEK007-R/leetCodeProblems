class Solution {
    public void merge(int[] nums,int l,int mid,int r){
        ArrayList<Integer> list=new ArrayList<>();
        int i=l;
        int j=mid+1;
        while(i<=mid&&j<=r){
            if(nums[i]<nums[j]){
                list.add(nums[i]);
                i++;
            }
            else{
                list.add(nums[j]);
                j++;
            }
        }
        while(i<=mid){
            list.add(nums[i]);
            i++;
        }
        while(j<=r){
            list.add(nums[j]);
            j++;
        }
        int k=0;
        for(i=l;i<=r;i++){
            nums[i]=list.get(k);
            k++;
        }
    }
    public void mergeSort(int[] nums,int l,int r){
        if(l<r){
            int mid=(l+r)/2;
            mergeSort(nums,l,mid);
            mergeSort(nums,mid+1,r);
            merge(nums,l,mid,r);
        }
    }
    public int[] sortArray(int[] nums) {
     mergeSort(nums,0,nums.length-1);
     return nums;    
    }
}