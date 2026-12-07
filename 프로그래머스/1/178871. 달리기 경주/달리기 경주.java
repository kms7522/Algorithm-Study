import java.util.*;

class Solution {
    public String[] solution(String[] players, String[] callings) {
        HashMap<String, Integer> hm = new HashMap<>();
        for(int i=0; i<players.length; i++) {
            hm.put(players[i], i);
        }
        for(String calling : callings) {
            int num = hm.get(calling);
            String tmp = players[num];
            players[num] = players[num - 1];
            players[num - 1] = tmp;
            hm.put(players[num], num);
            hm.put(players[num - 1], num - 1);
        }
        return players;
    }
}