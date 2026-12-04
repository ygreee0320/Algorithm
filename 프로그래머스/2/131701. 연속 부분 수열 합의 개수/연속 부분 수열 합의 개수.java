import java.util.*;

class Solution {
    public int solution(int[] elements) {
        int n = elements.length;
        List<Integer> list = new ArrayList<>();
        
        for (int l = 1; l <= n; l++) {
            int sum = 0;
            
            for (int i = 0; i < l; i++) { //초기값
                sum += elements[i];
                list.add(sum);
            }
            
            for (int s = 1; s < n; s++) { // 시작점
                int next = (s - 1 + l) % n;
                
                sum += elements[next];
                sum -= elements[s - 1];
                list.add(sum);
            }
        }
        
        Set<Integer> result = new HashSet<>(list);
        
        int answer = result.size();
        return answer;
    }
}