import java.util.*;

class Solution {
    public int solution(int n, int[][] edge) {
        List<Integer>[] graph = new ArrayList[n + 1];
        
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        for (int[] e : edge) {
            int a = e[0];
            int b = e[1];
            
            graph[a].add(b);
            graph[b].add(a);
        }
        
        int[] visited = new int[n + 1];
        int max_cnt = 0;
        
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{1, 0});
        
        visited[1] = -1;
        
        while (!q.isEmpty()) {
            int[] next = q.poll();
            int start = next[0];
            int cnt = next[1] + 1;
            
            for (int node : graph[start]) {
                if (visited[node] != 0) continue;
                
                visited[node] = cnt;
                q.add(new int[]{node, cnt});
                
                max_cnt = Math.max(max_cnt, cnt);
            }
        }
        
        int answer = 0;
        for (int node : visited) {
            if (node == max_cnt) answer++;    
        }
        
        return answer;
    }
}