import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int s : scoville) {
            pq.add(s);
        }
        while(pq.peek() < K && pq.size() > 1) {
            int s = pq.poll();
            s += pq.poll() * 2;
            pq.add(s);
            answer++;
        }
        if(pq.peek() < K) {
            answer = -1;
        }
        return answer;
    }
}