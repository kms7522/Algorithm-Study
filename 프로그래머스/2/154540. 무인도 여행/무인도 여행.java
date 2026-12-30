import java.util.*;

class Solution {
    int[] dx = {0, 0, 1, -1};
    int[] dy = {1, -1, 0, 0};
    int cnt;
    public int[] solution(String[] maps) {
        boolean[][] visited = new boolean[maps.length][maps[0].length()];
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0; i<maps.length; i++) {
            for(int j=0; j<maps[0].length(); j++){
                cnt = 0;
                dfs(i, j, maps, visited);
                if(cnt != 0) {
                    arr.add(cnt);
                }
            }
        }
        if(arr.size() == 0) {
            return new int[]{-1};
        }
        int[] answer = new int[arr.size()];
        for(int i=0; i<arr.size(); i++) {
            answer[i] = arr.get(i);
        }
        Arrays.sort(answer);
        return answer;
    }
    public void dfs(int x, int y, String[] maps, boolean[][] visited) {
        if(x<0 || x>=maps.length || y<0 || y>=maps[0].length() || maps[x].charAt(y) == 'X' || visited[x][y]) {
            return;
        }
        cnt += maps[x].charAt(y) - '0';
        visited[x][y] = true;
        for(int i=0; i<4; i++) {
            dfs(x+dx[i], y+dy[i], maps, visited);
        }
    }
}