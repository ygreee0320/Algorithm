import java.util.*;

class Solution {
    public int solution(int cacheSize, String[] cities) {
        List<String> cache = new ArrayList<>();
        int answer = 0;
        
        for (String city : cities) {
            city = city.toLowerCase();
            
            if (cache.contains(city)) { // hit
                answer += 1;
                cache.remove(city);
                cache.add(city);
            } else { // miss
                answer += 5;
                
                if (cacheSize == 0) continue;
                
                if (cache.size() == cacheSize) {
                    cache.remove(0);
                }
                
                cache.add(city);
            }
        }
        
        return answer;
    }
}