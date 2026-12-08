class Solution {
    public String removeStars(String s) {
        StringBuilder str=new StringBuilder();
        Stack <Character> st=new Stack<>();
        for(char ch:s.toCharArray())
        {
            if(ch=='*') st.pop();
            else st.push(ch);
        }
        for(char ch:st){
            str.append(ch);
        }
        return str.toString();
    }
}