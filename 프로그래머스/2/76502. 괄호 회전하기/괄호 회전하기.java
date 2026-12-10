import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        
        for (int i = 0; i < s.length(); i++) {
            String r = s.substring(i, s.length()) + s.substring(0, i);
            
            Deque<Character> q = new ArrayDeque<>();
            
            for (int j = 0; j < r.length(); j++) {
                char target = r.charAt(j);
                
                if (!q.isEmpty()) {
                    if (target == ']' && q.peek() == '[' ||
                       target == '}' && q.peek() == '{' ||
                       target == ')' && q.peek() == '(') {
                        q.pop();
                    } else {
                        q.push(target);
                    }
                } else {
                    q.push(target);
                }
            }
            
            if (q.isEmpty()) answer++;
        }
        
        return answer;
    }
}