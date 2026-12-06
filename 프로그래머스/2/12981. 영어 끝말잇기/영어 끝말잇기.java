import java.util.*;

class Solution {
    public int[] solution(int n, String[] words) {
        Map<String, Integer> map = new HashMap<>();
        
        int[] answer;
        int turn = 1;
        int idx = 0;
        char before = words[0].charAt(0);
        boolean end = false;
        
        for (int i = 0; i < words.length; i++) {
            idx++;
            
            if (idx > n) {
                turn++;
                idx = 1;
            }
            
            if (words[i].charAt(0) != before || map.containsKey(words[i])) {
                System.out.println(i);
                end = true;
                break;
            } else {
                map.put(words[i], 1);
                before = words[i].charAt(words[i].length() - 1);
            }
        }
        
        
        
        if (end) {
            answer = new int[]{idx, turn};
        } else {
            answer = new int[]{0, 0};
        }

        return answer;
    }
}