class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] result = {-1, -1};
        int start = search(nums, target, true);
        int end = search(nums, target, false);
        result[0] = start;
        result[1] = end;
        return result;
    }
    int search(int[] arr, int target, boolean findStartIndex){
        int ans = -1;
        int l=0, r=arr.length-1;
        while (l <= r){
            int m = l + (r - l)/2;
            if (target == arr[m]){
                   ans = m;
                   if (findStartIndex){
                    r = m - 1;
                   }else{
                    l = m + 1;
                   }
                }
            else if (target > arr[m])   l = m + 1;
            else r = m - 1;
        }
        return ans;
    }
}