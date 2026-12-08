class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=0, r=k-1;
        int s = 0;
        for (int i=0; i<k; i++) s += nums[i];
        int max_sum = s;
        while (r < nums.length - 1){
            s = s - nums[l] + nums[r+1];
            max_sum = Math.max(max_sum, s);
            r++;
            l++;
        }
        return (double) max_sum/k;
    }
}