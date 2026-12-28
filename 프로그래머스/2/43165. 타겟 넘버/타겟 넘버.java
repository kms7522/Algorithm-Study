class Solution {
    int answer = 0;
    public int solution(int[] numbers, int target) {
        dfs(numbers, target, 0, 0);
        return answer;
    }
    public void dfs(int[] numbers, int target, int tmp, int index) {
        if(index == numbers.length) {
            if(tmp == target) {
                answer++;
            }
            return;
        }
        dfs(numbers, target, tmp + numbers[index], index + 1);
        dfs(numbers, target, tmp - numbers[index], index + 1);
        return;
    }
}