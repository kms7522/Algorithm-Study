import java.util.*;

class Solution {
    public int[] solution(int[] arr, int divisor) {
        List<Integer> li = new ArrayList<>();
        for(int temp : arr) {
            if(temp % divisor == 0)
                li.add(temp);
        }
        int[] answer = new int[li.size()];
        if(li.size() >= 1) {
            int size = 0;
            for(int temp : li) {
                answer[size++] = temp;
            }
            Arrays.sort(answer);
            return answer;
        }
        else {
            int[] a = { -1 };
            return a;
        }
    }
}