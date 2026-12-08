import java.io.*;
import java.util.*;

public class Main {
	static int m;
	static int[] numbers;
	static boolean[] selected;
	static int[] save;
	static StringBuilder result = new StringBuilder();
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		
		numbers = new int[n];
		selected = new boolean[n];
		save = new int[m];
		
		st = new StringTokenizer(br.readLine());
		
		for (int i = 0; i < n; i++) {
			numbers[i] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(numbers);
		backtraking(0);
		System.out.println(result.toString());
	}
	
	static void backtraking(int depth) {
		if (depth == m) {
			for (int i = 0; i < m; i++) {
				if (i > 0) {
					result.append(' ');
				}
				
				result.append(save[i]);
			}
			result.append('\n');
			return;
		}
		
		int prev = -1;
		
		for (int i = 0; i < numbers.length; i++) {
			if (selected[i]) continue;
			if (numbers[i] == prev) continue;
			
			save[depth] = numbers[i];
			selected[i] = true;
			prev = numbers[i];
			
			backtraking(depth + 1);
			selected[i] = false;
		}
	}
}