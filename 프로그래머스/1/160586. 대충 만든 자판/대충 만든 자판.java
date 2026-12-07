class Solution {
    public int[] solution(String[] keymap, String[] targets) {
        int[] cnt = new int[26];
        for(int i=0; i<keymap.length; i++) {
            for(int j=0; j<keymap[i].length(); j++) {
                char c = keymap[i].charAt(j);
                if(cnt[c-'A'] == 0 || cnt[c-'A'] > j+1) {
                    cnt[c-'A'] = j+1;
                }
            }
        }
        int[] answer = new int[targets.length];
        for(int i=0; i<targets.length; i++) {
            int tmp = 0;
            for(int j=0; j<targets[i].length(); j++) {
                char c = targets[i].charAt(j);
                if(cnt[c-'A'] == 0) {
                    tmp = - 1;
                    break;
                }
                tmp += cnt[c-'A'];
            }
            answer[i] = tmp;
        }
        return answer;
    }
}