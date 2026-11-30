class Solution {
    public int maxVowels(String s, int k) {
        int sum=0;int maxSum=0;
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))){
                sum++;
            }
        }
        maxSum=sum;
        for(int i=k;i<s.length();i++){
            if(isVowel(s.charAt(i-k))){
                sum--;
            }
            if(isVowel(s.charAt(i))){
                sum++;
            }
            maxSum=Math.max(maxSum,sum);
        }
        return maxSum;
    }
    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' ||c == 'o' || c == 'u';
        }
}