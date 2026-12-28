class Solution {
    public int findContentChildren(int[] g, int[] s) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int childrenSatisfied = 0;
        
        for (int num : s) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        for (int i = 0; i < g.length; i++) {
            int num = g[i];
            
            // Find the smallest key in the map that is >= num
            int bestCookie = Integer.MAX_VALUE;
            for (int key : map.keySet()) {
                if (key >= num && key < bestCookie) {
                    bestCookie = key;
                }
            }
            
            // If we found a valid cookie, use it and update the map
            if (bestCookie != Integer.MAX_VALUE) {
                childrenSatisfied += 1;
                map.put(bestCookie, map.get(bestCookie) - 1);
                
                if (map.get(bestCookie) == 0) {
                    map.remove(bestCookie);
                }
            }
        }
        
        return childrenSatisfied;
    }
}
