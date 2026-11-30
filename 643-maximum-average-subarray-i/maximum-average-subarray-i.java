class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0;double maxiAvg=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        maxiAvg=sum;
        for(int i=k;i<nums.length;i++){
            sum+=nums[i];
            sum-=nums[i-k];
            maxiAvg=Math.max(maxiAvg,sum);
        }
        return maxiAvg/k;
    }
}