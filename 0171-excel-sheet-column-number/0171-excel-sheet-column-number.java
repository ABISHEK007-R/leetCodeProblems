class Solution {
    public int titleToNumber(String string) {
            int n=string.length();
        int temp=n-1;
       int result=0;
       for(int i=0;i<n;i++){
        result=result+((string.charAt(i)-'A'+1)*(int)(Math.pow(26,temp)));
           temp--;
       }
       return result;   
    }
}