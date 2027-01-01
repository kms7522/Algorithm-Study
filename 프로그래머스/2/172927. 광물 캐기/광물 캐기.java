import java.util.*;

class Solution {
    public int solution(int[] picks, String[] minerals) {
        int answer = 0;

        int total = picks[0] + picks[1] + picks[2];
        int len = Math.min(total * 5, minerals.length);

        int[][] groups = new int[(len + 4) / 5][3];

        for (int i = 0; i < len; i++) {
            if (minerals[i].equals("diamond")) {
                groups[i / 5][0]++;
            } else if (minerals[i].equals("iron")) {
                groups[i / 5][1]++;
            } else {
                groups[i / 5][2]++;
            }
        }

        Arrays.sort(groups, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(b[0], a[0]);
        });

        for (int[] group : groups) {
            int d = group[0];
            int i = group[1];
            int s = group[2];

            if (picks[0] > 0) {
                answer += d + i + s;
                picks[0]--;
            } else if (picks[1] > 0) {
                answer += d * 5 + i + s;
                picks[1]--;
            } else if (picks[2] > 0) {
                answer += d * 25 + i * 5 + s;
                picks[2]--;
            }
        }

        return answer;
    }
}