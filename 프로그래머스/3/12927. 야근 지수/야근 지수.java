import java.util.*;

class Solution {
    public long solution(int n, int[] works) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        for (int work : works) {
            pq.add(work);
        }
        
        for (int i = 0; i < n; i++) {
            if (pq.isEmpty()) break;
            
            int work = pq.poll();
            if (work > 0) {
                pq.add(work - 1);
            }
        }
        
        long answer = 0;
        
        for (int work : pq) {
            answer += work * work;
        }
        
        return answer;
    }
}