class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder stack=new StringBuilder();
        for(char ch:num.toCharArray()){
            while(k>0 && stack.length()>0 && stack.charAt(stack.length()-1)>ch){
                 stack.deleteCharAt(stack.length()-1);
                 k--;
            }
            stack.append(ch);
        }
        while(k>0){
            stack.deleteCharAt(stack.length()-1);
                 k--;
        }
        int i=0;
        while(i<stack.length()-1 && stack.charAt(i)=='0') i++;
        String ans=stack.substring(i);
        return ans.length()==0?"0":ans;

    }
}