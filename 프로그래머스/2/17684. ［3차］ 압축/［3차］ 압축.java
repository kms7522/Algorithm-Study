import java.util.*;

class Solution {
    public int[] solution(String msg) {
        HashMap<String, Integer> hm = new HashMap<>();
        ArrayList<Integer> arr = new ArrayList<>();
        int tmp = 0;
        int cnt = 1;
        for(int i=0; i<26; i++) {
            char c = (char)('A' + i);
            hm.put(String.valueOf(c), cnt++);
        }
        for(int i=0; i<msg.length(); i++) {
            for(int j=i; j<msg.length(); j++) {
                String str = msg.substring(i,j+1);
                if(!hm.containsKey(str)) {
                    hm.put(str,cnt++);
                    arr.add(hm.get(msg.substring(i,j)));
                    i=j-1;
                    break;
                }
                else if(j==msg.length() -1) {
                    arr.add(hm.get(msg.substring(i,j+1)));
                    i=j;
                }
            }
        }
        int[] answer = new int[arr.size()];
        for(int i=0; i<arr.size(); i++) {
            answer[i] = arr.get(i);
        }
        return answer;
    }
}