import java.util.*;

class Solution {
    static boolean[] visited;
    public int solution(int n, int[][] wires) {
        int answer = 100;
        for(int j=0; j<wires.length; j++) {
            visited = new boolean[n+1];
            List<Integer>[] graph = new ArrayList[n + 1];

            for (int i = 1; i <= n; i++) {
                graph[i] = new ArrayList<>();
            }

            for (int i=0; i<wires.length; i++) {
                if(i==j)
                    continue;
                int a = wires[i][0];
                int b = wires[i][1];
                
                graph[a].add(b);
                graph[b].add(a);
            }
            answer = Math.min(answer, Math.abs(n-dfs(1, graph)*2));
        }
        
        return answer;
    }
    static int dfs(int node, List<Integer>[] graph) {
        visited[node] = true;
        int count = 1;

        for (int next : graph[node]) {
            if (!visited[next]) {
                count += dfs(next, graph);
            }
        }

        return count;
    }
}