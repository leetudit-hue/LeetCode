class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[]pse = new int[n];
        int[]nse = new int[n];
        Stack<Integer>st = new Stack<>();
        Stack<Integer>stt = new Stack<>();
        pse[0] = -1;
        st.push(0);
        for(int i = 1 ; i < n ; i++){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                pse[i] = -1;
            }
            else{
                pse[i] = st.peek();
            }
            st.push(i);
        }
        nse[n - 1] = -1;
        stt.push(n - 1);
        for(int i = n - 2 ; i >= 0 ; i--){
            while(!stt.isEmpty() && heights[stt.peek()] >= heights[i]){
                stt.pop();
            }
            if(stt.isEmpty()){
                nse[i] = -1;
            }
            else{
                nse[i] = stt.peek();
            }
            stt.push(i);
        }
        for(int i = 0 ; i < n ; i++){
            if(nse[i] == -1){
                nse[i] = n;
            }
        }
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i < n ; i++){
            int l = (i - pse[i]) + (nse[i] - i) - 1;
            int area = l * heights[i];
            max = Math.max(max , area);
        }
        return max;
    }
}