import java.util.*;

class Solution {
    public int solution(int[] elements) {
        int n = elements.length;
        Set<Integer> result = new HashSet<>();
        
        for (int l = 1; l <= n; l++) { // 수열 길이
            int sum = 0;
            
            for (int i = 0; i < l; i++) { //초기값
                sum += elements[i];
            }
            
            result.add(sum);
            
            for (int s = 1; s < n; s++) { // 시작점
                int next = (s - 1 + l) % n;
                
                sum += elements[next];
                sum -= elements[s - 1];
                
                result.add(sum);
            }
        }
        
        return result.size();
    }
}