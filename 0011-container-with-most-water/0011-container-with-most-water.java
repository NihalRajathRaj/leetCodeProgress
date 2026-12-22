class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length-1, maxwater = 0;
        while(left < right)   {
            int h = Math.min(height[left], height[right]);
            int distance = right - left;
            maxwater = Math.max(maxwater, h*distance);
            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxwater;
    }
}