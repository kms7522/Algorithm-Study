import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        Stack<Integer> st = new Stack<>();
        int[] answer = new int[prices.length];
        for(int i=0; i<prices.length; i++) {
            while(!st.isEmpty()) {
                int tmp = st.peek();
                if(prices[tmp] <= prices[i]) {
                    st.push(i);
                    break;
                }
                answer[tmp] = i-tmp;
                st.pop();
            }
            st.push(i);
        }
        while(!st.isEmpty()) {
            int tmp = st.peek();
            answer[tmp] = prices.length - tmp - 1;
            st.pop();
        }
        return answer;
    }
}