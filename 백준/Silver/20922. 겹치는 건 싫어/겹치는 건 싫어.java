import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken());
		int k = Integer.parseInt(st.nextToken());
		
		int[] nums = new int[n];
		
		st = new StringTokenizer(br.readLine());
		
		for (int i = 0; i < n; i++) {
			nums[i] = Integer.parseInt(st.nextToken());
		}
		
		int answer = 0;
		int left = 0;
		
		Map<Integer, Integer> cnt = new HashMap<>();
		
		for (int i = 0; i < n; i++) {
			cnt.put(nums[i], cnt.getOrDefault(nums[i], 0) + 1);
			
			if (cnt.get(nums[i]) > k) {
				while (left < i) {
					cnt.put(nums[left], cnt.get(nums[left]) - 1);
					left++;
					
					if (cnt.get(nums[i]) <= k) break;
				}
			} else {
				answer = Math.max(answer, i - left + 1);
			}
		}
		
		System.out.println(answer);
	}
}