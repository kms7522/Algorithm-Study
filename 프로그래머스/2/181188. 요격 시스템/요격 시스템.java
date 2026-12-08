import java.util.*;

class Solution {
    public int solution(int[][] targets) {
        int answer = 0;

        Arrays.sort(targets, (a, b) -> Integer.compare(a[1], b[1]));

        int end = -1;

        for (int[] target : targets) {
            int start = target[0];
            if (start >= end) {
                answer++;
                end = target[1];
            }
        }

        return answer;
    }
}
