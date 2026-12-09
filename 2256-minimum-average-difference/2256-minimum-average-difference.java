class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n==1) return 0;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Integer.MAX_VALUE;
        int idx = 0;

        for(int i=0;i<n-1;i++){
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            long diff = Math.abs((leftSum / (i + 1)) - (rightSum / (n - 1 - i)));
            if(diff==0) return i;
            if(diff<minDiff){
                minDiff = diff;
                idx = i;
            }
        }
        if(totalSum/n < minDiff) idx = n-1;
        return idx;
    }
}