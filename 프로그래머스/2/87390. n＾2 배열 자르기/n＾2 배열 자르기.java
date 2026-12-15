class Solution {
    public int[] solution(int n, long left, long right) {
        int len = (int)(right - left) + 1;
        int[] answer = new int[len];
        for(int i=0; i<answer.length; i++) {
            long tmp = left + i;
            int a = (int)(tmp/n) + 1;
            int b = ((int)(tmp%n) >= a) ? (int)(tmp%n) - a + 1 : 0;
            answer[i] = a + b;
        }
        return answer;
    }
}