class Solution {
    public long solution(int n, int[] times) {
        long left = 0;
        long min = times[0];

        for (int time : times) {
            min = Math.min(min, time);
        }

        long right = min * n;
        long mid = 0;
        while(left<=right) {
            mid = (left+right)/2;
            long cnt = 0;
            for (int time : times) {
                cnt += mid / time;
            }
            if(cnt >= n) {
                right = mid - 1;
            } 
            else {
                left = mid + 1;
            }
        }
        return left;
    }
}