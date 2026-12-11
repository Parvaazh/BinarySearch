class Solution {
    private int prefix[];
    private int total;
    private Random random;

    public Solution(int[] w) {
        prefix=new int[w.length];
        random=new Random();
        int sum=0;
        for(int i=0;i<w.length;i++){
            sum+=w[i];
            prefix[i]=sum;
        }
        total=sum;
    }
    public int pickIndex() {
        int target = random.nextInt(total) + 1;
        int left = 0;
        int right = prefix.length - 1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(prefix[mid]>=target){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return left;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */