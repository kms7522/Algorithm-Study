import java.util.*;

class Solution {
    public int solution(int[] diffs, int[] times, long limit) {
        int left = 1;
        int right = 0;

        for (int diff : diffs) {
            right = Math.max(right, diff);
        }
        
        while(left <= right) {
            int mid = (left + right) / 2;
            long cnt = times[0];
            for(int i=1; i<diffs.length; i++) {
                cnt += times[i];
                if(diffs[i] > mid) {
                    cnt += ((long) times[i] + times[i-1]) * (diffs[i] - mid);
                }
            }
            if(cnt <= limit) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }
        return left;
    }
}