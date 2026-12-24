class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int l = 0, r = n-1;
        int maxL = height[l], maxR = height[r];
        int result = 0;

        while(l < r){
            if(maxL < maxR){
                l += 1;
                maxL = Math.max(maxL, height[l]);
                result += maxL - height[l];
            }else{
                r -= 1;
                maxR = Math.max(maxR, height[r]);
                result += maxR - height[r];
            }
        }
        return result;
    }
}