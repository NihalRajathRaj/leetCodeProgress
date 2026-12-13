class Solution {
    public int findNumbers(int[] nums) {
        if (nums.length == 0)   return 0;
        int count = 0;
        for (int num : nums){
            if (isEven(num))   count++;
        }
        return count;
    }
    boolean isEven(int num){
        int digits = (int)(Math.log10(num))+1;
        return (digits % 2 == 0);
    }
}