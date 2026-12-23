class Solution {
    public long[] solution(long[] numbers) {
        long[] answer = new long[numbers.length];
        for(int i=0; i<numbers.length; i++) {
            long x = numbers[i];
            
            if(x%2 == 0) {
                answer[i] = x+1;
            }
            else {
                int index = 0;
                while ((x & (1L << index)) != 0) {
                    index++;
                }
                answer[i] = x + (1L << index)
                              - (1L << (index - 1));
            }
        }
        return answer;
    }
}