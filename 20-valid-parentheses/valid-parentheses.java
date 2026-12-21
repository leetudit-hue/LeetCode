class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        if(n % 2 != 0) return false;
        Stack<Character>st = new Stack<>();
        int idx = 0;
        while(idx < n){
            if(s.charAt(idx) == '(' || s.charAt(idx) == '{' || s.charAt(idx) == '['){
                st.push(s.charAt(idx));
            }
            else{
                if(st.size() == 0) return false;
                if(s.charAt(idx) == ')' && st.peek() != '(' || s.charAt(idx) == '}' && st.peek() != '{' || s.charAt(idx) == ']' && st.peek() != '[') return false;
                st.pop();
            }
            idx++;
        }
        return st.size() == 0;
    }
}