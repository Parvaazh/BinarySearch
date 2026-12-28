class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        
        int child = 0;  // Pointer for greed array g
        int cookie = 0; // Pointer for cookie size array s
        
        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) {
                child++; // Cookie is big enough, satisfy this child
            }
            cookie++; // Move to the next cookie either way
        }
        
        return child;
    }
}
