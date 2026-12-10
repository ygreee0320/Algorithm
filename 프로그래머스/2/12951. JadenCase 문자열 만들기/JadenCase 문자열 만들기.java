class Solution {
    public String solution(String s) {
        StringBuilder sb = new StringBuilder();
        
        boolean upper = true;
        for (int i = 0; i < s.length(); i++) {
            char target = s.charAt(i);
            
            if (upper) {
                sb.append(s.substring(i, i + 1).toUpperCase());
            } else {
                sb.append(s.substring(i, i + 1).toLowerCase());
            }
            
            if (target == ' ') {
                upper = true;
            } else {
                upper = false;
            }
        }
        
        return sb.toString();
    }
}