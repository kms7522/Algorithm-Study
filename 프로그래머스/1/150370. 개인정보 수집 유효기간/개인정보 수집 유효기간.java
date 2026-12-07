import java.util.*;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        ArrayList<Integer> arr = new ArrayList<>();
        HashMap<String, Integer> hm = new HashMap<>();
        
        for(String term : terms) {
            String[] str = term.split(" ");
            hm.put(str[0], Integer.parseInt(str[1]));
        }
        String[] tDate = today.split("\\.");
        int[] todayDate = new int[3];
        for(int j=0; j<3; j++) {
            todayDate[j] = Integer.parseInt(tDate[j]);
        }
        
        for(int i=0; i<privacies.length; i++) {
            String[] str = privacies[i].split(" ");
            int month = hm.get(str[1]);
            
            int[] tmp = new int[3];
            String[] pDate = str[0].split("\\.");
            for(int j=0; j<3; j++) {
                tmp[j] = Integer.parseInt(pDate[j]);
            }
            tmp[1] += month;
            tmp[0] += (tmp[1] - 1)/12;
            tmp[1] = (tmp[1] - 1) % 12 + 1;
            
            if(todayDate[0] > tmp[0]) {
                arr.add(i+1);
            }
            else if(todayDate[0] == tmp[0] && todayDate[1] > tmp[1]) {
                arr.add(i+1);
            }
            else if(todayDate[0] == tmp[0] && todayDate[1] == tmp[1]
                    && todayDate[2] >= tmp[2]) {
                arr.add(i+1);
            }
        }
        int[] answer = new int[arr.size()];
        for (int i = 0; i < arr.size(); i++) {
            answer[i] = arr.get(i);
        }
        return answer;
    }
}