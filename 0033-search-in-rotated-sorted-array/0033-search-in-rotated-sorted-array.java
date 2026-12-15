class Solution {
    public int search(int[] nums, int target) {
        int p = findPivot(nums);
        if (p == -1){
            return binarySearch(nums, target, 0, nums.length-1);
        }
        if (nums[p] == target){
            return p;
        }
        if (target >= nums[0]){
            return binarySearch(nums, target, 0, p-1);
        }
        return binarySearch(nums, target, p+1, nums.length-1);
    }
    int findPivot(int[] arr){
        int start = 0, end = arr.length-1;
        while (start <= end){
            int mid = start + (end - start)/2;
            if (mid < end && arr[mid] > arr[mid + 1])    return mid;
            if (mid > start && arr[mid] < arr[mid - 1])    return mid-1;
            if (arr[mid]  <= arr[start])    end = mid - 1;
            else    start = mid + 1;
        }
        return -1;
    }
    int binarySearch(int[] arr, int target, int start, int end){
        while (start <= end){
            int mid = start + (end-start)/2;
            if (target == arr[mid]) return mid;
            else if (target > arr[mid]) start = mid + 1;
            else end = mid - 1;
        }
        return -1;
    }
}