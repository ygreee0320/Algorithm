class Solution {
    public int solution(int n) {
        int answer = 0;
        
        int left = 1;
        int sum = 0;
        
        for (int i = 1; i <= n; i++) {
            sum += i;
            
            if (sum < n) {
                continue;
            } else if (sum == n) {
                answer++;
            }
            
            while (sum >= n) {
                sum -= left;
                left++;
                
                if (sum == n) {
                    answer++;
                }
            }
        }
        
        return answer;
    }
}