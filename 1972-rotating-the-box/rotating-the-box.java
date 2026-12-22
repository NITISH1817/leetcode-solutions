class Solution {
    public char[][] rotateTheBox(char[][] ch) {
        int n=ch.length;
        int m=ch[0].length;
        char[][] h=new char[m][n];
        for(int i=0;i<n;i++){
            int edge=m-1;
            for(int j=m-1;j>=0;j--){        
                if(ch[i][j]=='*') edge=j-1;
                else if(ch[i][j]=='#'){
                    ch[i][j]='.';
                    ch[i][edge]='#';
                    edge--;
                }   
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                h[j][n-i-1]=ch[i][j];
            }
        }
        return h;
    }
}