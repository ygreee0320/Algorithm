import java.io.*;
import java.util.*;

public class Main {
	static int[] dx = new int[] {0, 0, 1, -1};
	static int[] dy = new int[] {1, -1, 0, 0};
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken());
		int k = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[n][n];
		List<int[]> viruses = new ArrayList<>();
		
		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			
			for (int j = 0; j < n; j++) {
				int type = Integer.parseInt(st.nextToken());
				map[i][j] = type;
				
				if (type != 0) {
					viruses.add(new int[]{i, j, 0});
				}
			}
		}
		
		st = new StringTokenizer(br.readLine());
		
		int s = Integer.parseInt(st.nextToken());
		int x = Integer.parseInt(st.nextToken()) - 1;
		int y = Integer.parseInt(st.nextToken()) - 1;

		viruses.sort((a, b) -> {
			int typeA = map[a[0]][a[1]];
			int typeB = map[b[0]][b[1]];
			return Integer.compare(typeA, typeB);
		});
		
		Queue<int[]> q = new LinkedList<>();
		q.addAll(viruses);
		
		while(!q.isEmpty()) {
			int[] next = q.poll();
			int cx = next[0];
			int cy = next[1];
			int t = next[2];
			
			if (t == s) break;
			
			for (int i = 0; i < 4; i++) {
				int nx = cx + dx[i];
				int ny = cy + dy[i];
				
				if (nx < 0 || ny < 0 || nx >= n || ny >= n) continue;
				if (map[nx][ny] != 0) continue;
				
				map[nx][ny] = map[cx][cy];
				q.add(new int[] {nx, ny, t + 1});
			}
		}
		
		System.out.println(map[x][y]);
	}
}