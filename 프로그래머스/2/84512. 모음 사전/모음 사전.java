
class Solution {
    int answer = 0;
    boolean found = false;
    public int solution(String word) {
        dfs("", word);
        return answer;
    }
    void dfs(String current, String word) {
        if(found) {
            return;
        }
        
        if(!current.equals("")) {
            answer++;
        }
        
        if(current.equals(word)) {
            found = true;
            return;
        }
        
        if(current.length() == 5) {
            return;
        }

        dfs(current+'A',word);
        dfs(current+'E',word);
        dfs(current+'I',word);
        dfs(current+'O',word);
        dfs(current+'U',word);
    }
}