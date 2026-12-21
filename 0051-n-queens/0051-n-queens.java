class Solution {
    public List<List<String>> solveNQueens(int n) {
        int[][] arr=new int[n][n];
        List<List<String>> result=new ArrayList<>();
        placeQueen(0,arr,0,result);
        return result;
    }

    public boolean isSafe(int i,int j,int[][] arr) {
        for(int k=0;k<j;k++) {
            if(arr[i][k]==1) return false;
        }
        int u=i,d=j;
        while(u>=0&&d>=0) {
            if(arr[u][d]==1) return false;
            u--;d--;
        }
        u=i;d=j;
        while(u<arr.length&&d>=0) {
            if(arr[u][d]==1) return false;
            u++;d--;
        }
        return true;
    }

    public void placeQueen(int j,int[][] arr,int q,List<List<String>> result) {
        if(j==arr.length) {
            List<String> board=new ArrayList<>();
            for(int k=0;k<arr.length;k++) {
                StringBuilder row=new StringBuilder();
                for(int l=0;l<arr.length;l++) {
                    row.append(arr[k][l]==1?'Q':'.');
                }
                board.add(row.toString());
            }
            result.add(board);
            return;
        }
        for(int i=0;i<arr.length;i++) {
            if(isSafe(i,j,arr)) {
                arr[i][j]=1;
                q++;
                placeQueen(j+1,arr,q,result);
                arr[i][j]=0;
                q--;
            }
        }
    }
}