import java.io.*;
import java.util.*;

public class Main {
	static int n;
	static int[] numbers;
	static int[] opers = new int[4];
	
	static int max = Integer.MIN_VALUE;
	static int min = Integer.MAX_VALUE;
	
	public static void main(String args[]) throws Exception	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		n = Integer.parseInt(br.readLine());
		numbers = new int[n];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			numbers[i] = Integer.parseInt(st.nextToken());
		}
		
		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < 4; i++) {
			opers[i] = Integer.parseInt(st.nextToken());
		}
		
		dfs(1, numbers[0]);
		
		System.out.println(max);
		System.out.println(min);
	}
	
	static void dfs(int depth, int result) {
		if (depth == n) {
			max = Math.max(max, result);
			min = Math.min(min, result);
			return;
		}
		
		int next = numbers[depth];
		
		for (int op = 0; op < 4; op++) {
			if (opers[op] == 0) continue;
			
			int nextResult;
			
			if (op == 0) {
				nextResult = result + next;
			} else if (op == 1) {
				nextResult = result - next;
			} else if (op == 2) {
				nextResult = result * next;
			} else {
				nextResult = result / next;
			}
			
			opers[op]--;
			dfs(depth + 1, nextResult);
			opers[op]++;
		}
	}
}