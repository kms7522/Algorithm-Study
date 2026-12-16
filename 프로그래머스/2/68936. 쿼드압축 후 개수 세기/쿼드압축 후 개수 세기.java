class Solution {
    int[] answer = {0, 0};
    public int[] solution(int[][] arr) {
        dfs(0,0,arr.length,arr);
        return answer;
    }
    public void dfs(int row, int col, int size, int[][] arr) {
        if(size == 1) {
            answer[arr[row][col]]++;
            return;
        }
        int check = arr[row][col];
        for(int i=row; i<row+size; i++) {
            for(int j=col; j<col+size; j++) {
                if(arr[i][j] != arr[row][col]) {
                    dfs(row, col, size/2, arr);
                    dfs(row, col+size/2, size/2, arr);
                    dfs(row+size/2, col, size/2, arr);
                    dfs(row+size/2, col+size/2, size/2, arr);
                    return;
                }
            }
        }
        answer[arr[row][col]]++;
        return;
    }
}