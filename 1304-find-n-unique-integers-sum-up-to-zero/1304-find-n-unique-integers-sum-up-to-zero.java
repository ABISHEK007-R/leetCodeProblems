class Solution {
    public int[] sumZero(int n) {
     int ans[]=new int[n];
     int j=1;
     for(int i=0;i<n;i++){
      ans[i]=-1*j;
      if(++i!=n)
      ans[i]=j;
      j++;
     }
     if(n%2!=0){
        ans[n-1]=0;
     }
     return ans;    
    }
}