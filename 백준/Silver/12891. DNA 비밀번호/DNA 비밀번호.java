import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int s = Integer.parseInt(st.nextToken());
		int p = Integer.parseInt(st.nextToken());
		
		String dna = br.readLine();
		int[] type = new int[4]; // {A, C, G, T}
		
		st = new StringTokenizer(br.readLine());
		
		for (int i = 0; i < 4; i++) {
			type[i] = Integer.parseInt(st.nextToken());
		}
		
		int result = 0;
		
		for (int i = 0; i < p; i++) {
			char target = dna.charAt(i);
			
			if (target == 'A') {
				type[0]--; 
			} else if (target == 'C') {
				type[1]--;
			} else if (target == 'G') {
				type[2]--;
			} else if (target == 'T') {
				type[3]--;
			}
		}
		
		boolean firstCorrect = true;
		
		for (int i = 0; i < 4; i++) {
			if (type[i] > 0) {
				firstCorrect = false;
				break;
			}
		}
		
		if (firstCorrect) result++;
		
		for (int i = 1; i <= s - p; i++) {
			char before = dna.charAt(i - 1);
			char next = dna.charAt(i + p - 1);
			
			if (before == 'A') {
				type[0]++;
			} else if (before == 'C') {
				type[1]++;
			} else if (before == 'G') {
				type[2]++;
			} else if (before == 'T') {
				type[3]++;
			}
			
			if (next == 'A') {
				type[0]--; 
			} else if (next == 'C') {
				type[1]--;
			} else if (next == 'G') {
				type[2]--;
			} else if (next == 'T') {
				type[3]--;
			}
			
			boolean correct = true;
			
			for (int j = 0; j < 4; j++) {
				if (type[j] > 0) {
					correct = false;
					break;
				}
			}
			
			if (correct) result++;
		}
		
		System.out.println(result);
	}
}