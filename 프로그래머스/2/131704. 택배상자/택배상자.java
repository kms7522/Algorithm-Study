import java.util.*;

class Solution {
    public int solution(int[] order) {
        int answer = 0;
        Stack<Integer> st = new Stack<>();
        int index = 0;
        for(int i=1; i<=order.length; i++) {
            if(order[index] == i) {
                answer++;
                index++;
                while(!st.isEmpty() && st.peek() == order[index]) {
                    st.pop();
                    answer++;
                    index++;
                }
            }
            else {
                st.push(i);
            }
        }
        return answer;
    }
}