import java.io.*;
import java.util.*;

public class Main {
	static int[][] visited;
	static int[] dx = {0, 0, 1, -1};
	static int[] dy = {1, -1, 0, 0};
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		
		int[][] map = new int[n][n];
		int max = 0;
		
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			for (int j = 0; j < n; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
				max = Math.max(max, map[i][j]);
			}
		}
		
		int result = 1;
		
		for (int s = 1; s <= max; s++) {
			visited = new int[n][n];
			int cnt = 0;
			
			for (int i = 0; i < n; i++) {
				Arrays.fill(visited[i], 1); // 1: 잠기지 않은, 0: 잠김, -1: 잠기지 않고 방문o
			}
			
			for (int i = 0; i < n; i++) { // 잠김 처리
				for (int j = 0; j < n; j++) {
					if (map[i][j] <= s) visited[i][j] = 0;
				}
			}
			
			for (int i = 0; i < n; i++) { // 조사 시작
				for (int j = 0; j < n; j++) {
					if (visited[i][j] == 1) {
						bfs(i, j, n);
						cnt++;
					}
				}
			}
			
			result = Math.max(result, cnt);
		}
		
		System.out.println(result);
	}
	
	private static void bfs(int x, int y, int n) {
		Queue<int[]> q = new LinkedList<>();
		q.add(new int[] {x, y});
		visited[x][y] = -1;
		
		while(!q.isEmpty()) {
			int[] next = q.poll();
			
			for (int i = 0; i < 4; i++) {
				int nx = next[0] + dx[i];
				int ny = next[1] + dy[i];
				
				if (nx < 0 || ny < 0 || nx >= n || ny >= n) continue;
				
				if (visited[nx][ny] == 1) {
					q.add(new int[] {nx, ny});
					visited[nx][ny] = -1;
				}
			}
		}
		
		return;
	}
}