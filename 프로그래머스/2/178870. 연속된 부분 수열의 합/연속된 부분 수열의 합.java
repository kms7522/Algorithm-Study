class Solution {
    public int[] solution(int[] sequence, int k) {
        int[] answer = {0, 1000000};
        int left = 0;
        int right = 0;
        int cnt = sequence[0];
        while(left < sequence.length) {
            if(cnt < k) {
                if(right == sequence.length - 1) {
                    break;
                }
                cnt += sequence[++right];
            }
            else if(cnt > k) {
                cnt -= sequence[left++];
            }
            else {
                if(right - left < answer[1] - answer[0]) {
                    answer[0] = left;
                    answer[1] = right;
                }
                cnt -= sequence[left++];
            }
        }
        return answer;
    }
}