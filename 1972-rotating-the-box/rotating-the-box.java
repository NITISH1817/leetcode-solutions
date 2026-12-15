class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int m=boxGrid.length;
        int n=boxGrid[0].length;
        char[][] ans=new char[n][m];
        for(int i=0;i<m;i++){
            int edge=n-1;
            for(int j=n-1;j>=0;j--){
                if(boxGrid[i][j]=='*') edge=j-1;
                else if(boxGrid[i][j]=='#'){
                    boxGrid[i][j]='.';
                    boxGrid[i][edge]='#';
                    edge--;
                }

            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ans[j][m-i-1]=boxGrid[i][j];
            }
        }
        return ans;
    }
}