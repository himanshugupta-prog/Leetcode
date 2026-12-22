import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }


        int distinct = map.size();
        if (distinct <= k) {
            return 0;
        }


        ArrayList<Integer> counts = new ArrayList<>(map.values());
        Collections.sort(counts);


        int deletions = 0;
        int toRemove = distinct - k;

        for (int i = 0; i < toRemove; i++) {
            deletions = deletions + counts.get(i);
        }

        return deletions;
    }
}