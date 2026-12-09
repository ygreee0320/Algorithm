import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int R = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[N][M];
		
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			
			for (int j = 0; j < M; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		int size = Math.min(N, M) / 2;
		
		// 회전
		for (int r = 0; r < R; r++) {
			for (int k = 0; k < size; k++) {
				int startN = 0 + k;
				int endN = N - 1 - k;
				int startM = 0 + k;
				int endM = M - 1 - k;
				
				int target = map[startN][startM];
				
				for (int j = startM; j < endM; j++) {
					map[startN][j] = map[startN][j + 1];
				}
				
				for (int i = startN; i < endN; i++) {
					map[i][endM] = map[i + 1][endM];
				}
				
				for (int j = endM; j > startM; j--) {
					map[endN][j] = map[endN][j - 1];
				}
				
				for (int i = endN; i > startN; i--) {
					map[i][startM] = map[i - 1][startM];
				}
				
				map[startN + 1][startM] = target;
			}
		}
		
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < M; j++) {
				sb.append(map[i][j]).append(" ");
			}
			sb.append("\n");
		}
		
		System.out.println(sb.toString());
	}
}