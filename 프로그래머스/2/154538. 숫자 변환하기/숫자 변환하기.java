import java.util.*;

class Solution {
    public int solution(int x, int y, int n) {
        int[] dp = new int[y+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[x] = 0;
        Queue<Integer> q = new ArrayDeque<>();
        int tmp = -1;
        q.offer(x);
        while(tmp != y && !q.isEmpty()) {
            tmp = q.poll();
            if (tmp + n <= y && dp[tmp + n] == Integer.MAX_VALUE) {
                dp[tmp + n] = dp[tmp] + 1;
                q.offer(tmp + n);
            }
            if (tmp * 2 <= y && dp[tmp * 2] == Integer.MAX_VALUE) {
                dp[tmp * 2] = dp[tmp] + 1;
                q.offer(tmp * 2);
            }
            if (tmp * 3 <= y && dp[tmp * 3] == Integer.MAX_VALUE) {
                dp[tmp * 3] = dp[tmp] + 1;
                q.offer(tmp * 3);
            }
        }
        if(dp[y] == Integer.MAX_VALUE)
            return -1;
        return dp[y];
    }
}