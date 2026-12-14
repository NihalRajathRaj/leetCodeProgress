/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray arr) {

        int peak = peakIndexInMountainArray(arr);
        int firstTry = OABinarySearch(arr, target, 0, peak);
        if (firstTry != -1){
            return firstTry;
        }
        //try to search in second half
        return OABinarySearch(arr, target, peak+1, arr.length()-1);
    }

    int peakIndexInMountainArray(MountainArray arr){
        int start = 0, end = arr.length()-1;
        while (start < end){
            int mid = start + (end - start)/2;
            if (arr.get(mid) > arr.get(mid + 1)) end = mid;
            else start = mid + 1;
        }
        return start;
    }

    int OABinarySearch(MountainArray arr, int target, int start, int end){
        boolean isAscending = arr.get(start) < arr.get(end);
        while (start <= end){
            int mid = start + (end - start)/2;
            if (isAscending){
                if (arr.get(mid) == target) return mid;
                else if (arr.get(mid) < target) start = mid + 1;
                else end = mid - 1;
            }else{
                if (arr.get(mid) == target) return mid;
                else if (arr.get(mid) > target) start = mid + 1;
                else end = mid - 1;
            }
        }
        return -1;
    }
}