class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1 && s.length()>=numRows) return s;
        StringBuilder[] rows=new StringBuilder[numRows];
        int r=0;
        int d=1;
        for(int i=0;i<numRows;i++)rows[i]=new StringBuilder();
        for(char ch:s.toCharArray()){
            rows[r].append(ch);
            if(r==0)d=1;
            else if(r==numRows-1)d=-1;
            r+=d;
        }
        StringBuilder ans=new StringBuilder();
        for(StringBuilder str:rows) ans.append(str);
        return ans.toString(); 
    }
}