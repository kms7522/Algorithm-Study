import java.util.*;

class Solution {
    public int[] solution(String s) {
        int[] answer = new int[s.length()];
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++) {
            char c = s.charAt(i);
            int tmp = -1;
            if(map.containsKey(c)) {
                tmp = i - map.get(c);
            }
            answer[i] = tmp;
            map.put(c, i);
        }
        return answer;
    }
}