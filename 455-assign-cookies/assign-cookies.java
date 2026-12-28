class Solution {
    public int findContentChildren(int[] g, int[] s) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int childrenSatisfied = 0;
        
        for (int num : s) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        for (int greed : g) {
            // Finds the smallest cookie size >= greed (or null if none exists)
            Integer cookie = map.ceilingKey(greed);
            
            if (cookie != null) {
                childrenSatisfied++;
                map.put(cookie, map.get(cookie) - 1);
                if (map.get(cookie) == 0) {
                    map.remove(cookie);
                }
            }
        }
        
        return childrenSatisfied;
    }
}
